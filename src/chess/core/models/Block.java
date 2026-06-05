package chess.core.models;

import java.util.Objects;
import java.util.Optional;

public class Block {
    private Piece piece;

    public boolean isOccupied() {
        return Objects.nonNull(piece);
    }

    public Optional<Piece> getPiece() {
        if(!isOccupied()) {
            return Optional.empty();
        }
        return Optional.of(piece);
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }
}
