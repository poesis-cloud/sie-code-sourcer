package cloud.poesis.sie.sourcer.dto.blackboard;

/**
 * Server-owned Blackboard lifecycle state.
 *
 * <p>Mirrors {@code BlackboardStatus} from {@code
 * sie/sie-blackboard-manager/def/blackboard/blackboard.puml}.
 */
public enum BlackboardStatus {
  OPEN,
  SEALING,
  SEALED,
  ABORTED
}
