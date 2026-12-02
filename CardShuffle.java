public class CardShuffle {
    static int NumCards;

    public static void main(String[] args) {
        for (int i = 3; i <= 999; i+=2){
            NumCards = i;
    
            int[] OriginalDeck = new int[NumCards];
            for (int j = 0; j < NumCards; j++) {
                OriginalDeck[j] = j;
            }

            int[] NewerDeck = shuffle(OriginalDeck);
            int count = 1;

            while (!CheckMatch(OriginalDeck, NewerDeck)) {
                NewerDeck = shuffle(NewerDeck);
                count++;
            }

            System.out.println("(" + NumCards + ", " + count + ")");;
        }
    }

    public static int[] shuffle(int[] deck) {
        int firstHalfLength = (deck.length) / 2;
        int[] firstHalf = new int[firstHalfLength];
        for (int i = 0; i < firstHalfLength; i++) {
            firstHalf[i] = deck[i];
        }

        int secondHalfLength = (deck.length + 1) / 2;
        int[] secondHalf = new int[secondHalfLength];
        for (int i = 0; i < secondHalfLength; i++) {
            secondHalf[i] = deck[firstHalfLength + i];
        }

        int[] newDeck = new int[deck.length];
        for (int i = 0; i < deck.length; i++) {
            if (i % 2 == 0) {
                newDeck[i] = secondHalf[i / 2];
            } else {
                newDeck[i] = firstHalf[(i - 1) / 2];
            }
        }

        return newDeck;
    }

    public static boolean CheckMatch(int[] OG, int[] New) {
        for (int i = 0; i < OG.length; i++) {
            if (OG[i] != New[i]) {
                return false;
            }
        }
        return true;
    }
}



/* 
cd /workspaces/QED 
javac CardShuffle.java 
java CardShuffle
*/