package dev.practice.patterns.exercises;

import java.util.function.Consumer;

/*
 * DP03 — Adapt and decorate a notification sender | 45 minutes
 * Patterns to practise: Adapter + Decorator
 * Implement adapt: convert Sender.send(recipient,text) to LegacySms.submit(text,recipient).
 * Implement logged: call log.accept("SEND:"+recipient) before exactly one delegate call.
 * Implement retrying: attempts >=1, retry only TemporaryFailure, at most attempts calls.
 * Return first success; after exhaustion rethrow the last TemporaryFailure instance.
 * Other runtime failures propagate immediately. Inputs non-null; no sleeps/network calls.
 * Design: wrappers must compose; logging outside retry logs once, inside logs per attempt.
 * Follow-up: discuss idempotency before retrying a real external notification.
 *
 * General interview-style practice; contract/tests are authored, not an exact company question.
 * Run: ./mvnw -Dtest=NotificationPipelineTest test
 * References: docs/DESIGN_PATTERNS.md#sources-and-evidence
 */
public class NotificationPipeline {

  public static Sender adapt(LegacySms legacy) {
    return (recipient, text) -> legacy.submit(text, recipient);
  }

  public static Sender logged(Sender delegate, Consumer<String> log) {
    return (recipient, text) -> {
      log.accept("SEND:" + recipient);
      return delegate.send(recipient, text);
    };
  }

  public static Sender retrying(Sender delegate, int attempts) {
    if (attempts < 1) {
      throw new IllegalArgumentException("attempts must be at least 1");
    }

    return (recipient, text) -> {
      TemporaryFailure lastFailure = null;
      for (int attempt = 0; attempt < attempts; attempt++) {
        try {
          return delegate.send(recipient, text);
        } catch (TemporaryFailure failure) {
          lastFailure = failure;
        }
      }

      throw lastFailure;
    };
  }

  @FunctionalInterface
  public interface Sender {

    String send(String recipient, String text);
  }

  @FunctionalInterface
  public interface LegacySms {

    String submit(String body, String phone);
  }

  public static class TemporaryFailure extends RuntimeException {

  }
}
