package be.kdg.battleships.ports.in;

import java.util.UUID;

public interface ResignUseCase {

    void resign(ResignCommand resignCommand);
}
