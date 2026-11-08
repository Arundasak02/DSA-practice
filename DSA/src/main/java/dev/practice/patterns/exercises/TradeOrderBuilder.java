package dev.practice.patterns.exercises;

/*
 * DP02 — Build validated immutable trade orders | 45 minutes
 * Patterns to practise: Builder
 * Complete Builder. Required symbol is nonblank and quantity >0; default type MARKET.
 * limit(priceCents) switches to LIMIT; market() switches to MARKET and clears the price.
 * LIMIT price must be positive; all validation occurs in build(), which throws IllegalArgumentException.
 * Setters return this. Builder may be reused; built immutable Order values cannot change afterwards.
 * Inputs non-null. MARKET Order.limitCents is null. Do not silently trim the symbol.
 * Design: explain builder reuse, validation timing and why the product has no setters.
 * Follow-up: add time-in-force and cross-field validation without a telescoping constructor.
 *
 * General interview-style practice; contract/tests are authored, not an exact company question.
 * Run: ./mvnw -Dtest=TradeOrderBuilderTest test
 * References: docs/DESIGN_PATTERNS.md#sources-and-evidence
 */
public class TradeOrderBuilder {

  public enum Type {MARKET, LIMIT}

  public record Order(String symbol, int quantity, Type type, Long limitCents) {

  }

  public static class Builder {
     private String symbol;
     private int quantity;
     private Long limitCents;
     private Type type =Type.MARKET;
    public Builder symbol(String symbol) {
        this.symbol = symbol;
        return this;

    }

    public Builder quantity(int quantity) {
        this.quantity=quantity;
        return this;

    }

    public Builder limit(long priceCents) {
      this.limitCents=priceCents;
      this.type=Type.LIMIT;
      return this;
    }

    public Builder market() {
      this.type=Type.MARKET;
      this.limitCents=null;
      return this;
    }

    public Order build() {
      if(symbol==null||symbol.isBlank()||quantity<=0||(limitCents!=null&&limitCents<1))
      {
        throw new IllegalArgumentException();
      }
      else
        return new Order(symbol,quantity,type,limitCents);
    }
  }
}
