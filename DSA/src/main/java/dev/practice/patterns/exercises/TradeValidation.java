package dev.practice.patterns.exercises;

import java.util.List;
import java.util.Optional;

/*
 * DP05 — Composable pre-trade validation chain | 45 minutes
 * Patterns to practise: Chain of Responsibility
 * chain(checks) snapshots ordered checks; validate returns the first nonempty rejection.
 * No later check runs after rejection; empty chain accepts. Propagate check exceptions unchanged.
 * Supply positiveQuantity() rejecting quantity <=0 with "QUANTITY" and maxNotional(limit)
 * rejecting quantity*priceCents > limit with "NOTIONAL". Equality accepts.
 * maxNotional limit >=0 or factory throws IllegalArgumentException; use overflow-safe comparison.
 * For maxNotional, quantity and price are nonnegative (earlier checks establish this).
 * All objects non-null. No broker/network integration.
 * Design: add a new compliance rule without editing the chain; explain rule ordering.
 *
 * General interview-style practice; contract/tests are authored, not an exact company question.
 * Run: ./mvnw -Dtest=TradeValidationTest test
 * References: docs/DESIGN_PATTERNS.md#sources-and-evidence
 */
public class TradeValidation {

  public static Check chain(List<Check> checks) {
    final List<Check> snapshot = List.copyOf(checks);
    return new Check() {
      @Override
      public Optional<String> validate(Trade trade) {
        for (Check check : snapshot) {
          Optional<String> rejection = check.validate(trade);
          if (rejection.isPresent()) {
            return rejection;
          }
        }
        return Optional.empty();
      }
    };
  }

  public static Check positiveQuantity() {
    return trade -> {
      if (trade.quantity <= 0) {
        return Optional.of("QUANTITY");
      }
      return Optional.empty();
    };
  }

  public static Check maxNotional(long limit) {
    if (limit < 0) {
      throw new IllegalArgumentException("limit must be >= 0");
    }
    return trade -> {
      long quantity = trade.quantity;
      long priceCents = trade.priceCents;
      if (quantity <= 0 || priceCents <= 0) {
        return Optional.empty();
      }
      if (quantity > limit / priceCents) {
        return Optional.of("NOTIONAL");
      }
      return Optional.empty();
    };
  }

  @FunctionalInterface
  public interface Check {

    Optional<String> validate(Trade trade);
  }

  public record Trade(long quantity, long priceCents) {

  }
}
