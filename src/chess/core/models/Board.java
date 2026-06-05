package chess.core.models;

import java.util.ArrayList;
import java.util.List;

public class Board {
    // two approaches - have a list of occupied blocks as my board set , this saves us memory because we are not storing
    // the blocks where no player is ever occupied.

    // another approach is to have a grid here in board where each a[x][y] is a block on the grid.
    // the pros of the approach are it is easier to understand

    // the con is memory amplification and the breach of encapsulation as the position of the block would be outside it's
    // entity and will be managed by the board class now.

    private List<Block> occupiedBlocks;
    private ArrayList<ArrayList<Block>> grid;
}
