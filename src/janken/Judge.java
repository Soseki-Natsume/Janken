package janken;
enum Result {
    WIN("勝ち"),
    LOSE("負け"),
    DRAW("あいこ"),
    INVALID("不正な入力");
    private final String label;
    Result(String label) {
        this.label = label;
    }
    @Override
    public String toString() {
        return label;
    }
}
public class Judge {
    private int playerHand;
    private int computerHand;
    public Judge(int playerHand, int computerHand) {
        this.playerHand = playerHand;
        this.computerHand = computerHand;
    }
    public Result result() {
        if (playerHand == computerHand) {
            return Result.DRAW;
        }
        switch (playerHand) {
            case 0:
                return (computerHand == 1) ? Result.WIN : Result.LOSE;
            case 1:
                return (computerHand == 2) ? Result.WIN : Result.LOSE;
            case 2:
                return (computerHand == 0) ? Result.WIN : Result.LOSE;
            default:
                return Result.INVALID;
        }
    }
}

