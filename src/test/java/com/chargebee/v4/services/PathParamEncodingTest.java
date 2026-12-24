package com.chargebee.v4.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.chargebee.v4.client.ChargebeeClient;
import com.chargebee.v4.internal.RetryConfig;
import com.chargebee.v4.transport.Request;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.transport.Transport;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Resource IDs in URL paths are percent-encoded")
class PathParamEncodingTest {

  private static final class RecordingTransport implements Transport {
    String lastUrl;

    @Override
    public Response send(Request request) {
      lastUrl = request.getUrl();
      return new Response(200, new HashMap<>(), "{}".getBytes());
    }

    @Override
    public CompletableFuture<Response> sendAsync(Request request) {
      return CompletableFuture.completedFuture(send(request));
    }
  }

  private final RecordingTransport transport = new RecordingTransport();
  private final ChargebeeClient client =
      ChargebeeClient.builder("key_test", "acme")
          .transport(transport)
          .retry(RetryConfig.builder().enabled(false).build())
          .build();

  @ParameterizedTest(name = "\"{0}\" -> \"{1}\"")
  @CsvSource({
    "RETENTIONOFFER-2MONTHS-20%OFF, RETENTIONOFFER-2MONTHS-20%25OFF",
    "summer sale, summer%20sale",
    "a/b, a%2Fb",
    "a?b, a%3Fb",
    "a#b, a%23b",
    "a+b, a%2Bb",
    "user@example.com, user%40example.com",
    "café, caf%C3%A9",
    "plain-ID_1.2, plain-ID_1.2"
  })
  void encodesIdInPath(String id, String encoded) throws Exception {
    client.coupons().retrieveRaw(id);

    assertTrue(
        transport.lastUrl.endsWith("/coupons/" + encoded),
        "unexpected URL: " + transport.lastUrl);
  }

  @Test
  void encodesIdWhenPathHasSuffix() throws Exception {
    client.coupons().deleteRaw("20%OFF");

    assertTrue(
        transport.lastUrl.endsWith("/coupons/20%25OFF/delete"),
        "unexpected URL: " + transport.lastUrl);
  }

  @Test
  void encodesIdForAsyncCalls() {
    client.coupons().deleteAsync("20%OFF").join();

    assertTrue(
        transport.lastUrl.endsWith("/coupons/20%25OFF/delete"),
        "unexpected URL: " + transport.lastUrl);
  }

  @Test
  void encodedIdIsEncodedAgain() throws Exception {
    // The SDK takes the raw ID. An ID that is already encoded is a different ID.
    client.coupons().retrieveRaw("20%25OFF");

    assertTrue(
        transport.lastUrl.endsWith("/coupons/20%2525OFF"),
        "unexpected URL: " + transport.lastUrl);
  }

  @Test
  void nullIdIsRejected() {
    IllegalArgumentException e =
        assertThrows(IllegalArgumentException.class, () -> client.coupons().retrieveRaw(null));
    assertEquals("Path parameter 'coupon-id' cannot be null", e.getMessage());
  }
}
