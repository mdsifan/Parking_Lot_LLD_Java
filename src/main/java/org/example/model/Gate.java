package org.example.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.enums.GateType;

@Getter
@RequiredArgsConstructor
public abstract class Gate {
    protected final String id;

    public abstract GateType getGateType();
}
