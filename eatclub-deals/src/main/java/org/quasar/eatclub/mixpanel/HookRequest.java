package org.quasar.eatclub.mixpanel;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record HookRequest(
    String action
) {
}
