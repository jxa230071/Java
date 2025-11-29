public class LyricsPlayer{
    public static void main(String[] args) {
        String[] lyrics = {"On an island in the sun", "We'll be playing and having fun", "And it makes me feel so fine",
                          "I can't control my brain"};
        int[] timing = {0, 1000, 4500, 6500};

        for(int i = 0; i < lyrics.length; i++){
            try {
                if(i == 0){
                    Thread.sleep(timing[i]);
                } 
                else {
                    Thread.sleep(timing[i] - timing[i - 1]);
                }
                for (int j = 0; j < lyrics[i].length(); j++) {
                    //System.out.print(lyrics[i].charAt(j));
                    System.out.print("\u001B[32m" + lyrics[i].charAt(j) + "\u001B[0m");
                    Thread.sleep(50);
                }
                System.out.println();
            } catch (InterruptedException e) {
                    e.printStackTrace();
            }
        }
    }
}