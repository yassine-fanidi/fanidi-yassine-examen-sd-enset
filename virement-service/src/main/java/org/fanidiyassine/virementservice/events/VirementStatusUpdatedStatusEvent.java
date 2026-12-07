package org.fanidiyassine.virementservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.fanidiyassine.virementservice.enums.VirementStatus;

@Getter
@AllArgsConstructor
public class VirementStatusUpdatedStatusEvent {
    private String virementId;
    private VirementStatus virementStatus;
}
