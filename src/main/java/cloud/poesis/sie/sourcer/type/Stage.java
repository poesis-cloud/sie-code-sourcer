package cloud.poesis.sie.sourcer.type;

/**
 * The 3 stages of the sourcing DAG.
 *
 * <p>Stages map 1-1 to the 3 blackboard panels declared in {@code def/components.puml}:
 *
 * <ul>
 *   <li>{@link #IDENTIFICATION} writes {@code sie:Definition.*Identity}
 *   <li>{@link #ARCHETYPING} writes {@code sie:Archetype.*Archetype}
 *   <li>{@link #STATEMENT} writes {@code sie:Statement.*Statement}
 * </ul>
 */
public enum Stage {
  IDENTIFICATION("sie:Definition", "Identity"),
  ARCHETYPING("sie:Archetype", "Archetype"),
  STATEMENT("sie:Statement", "Statement");

  private final String panel;
  private final String slotSuffix;

  Stage(String panel, String slotSuffix) {
    this.panel = panel;
    this.slotSuffix = slotSuffix;
  }

  public String panel() {
    return panel;
  }

  public String slotSuffix() {
    return slotSuffix;
  }
}
