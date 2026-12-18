package org.neurolab.singleNeuron;

public final class LearningRateExplosionDemo {

    private static final int TOTAL_STEPS = 5000;
    private static final int PRINT_EVERY = 500;

    public static void explode(double learningRate) {
        // learningRate aka size of each push, at least for me.
        System.out.println("learningRate = " + learningRate);

        double w = 1.0; // demo simulate for a single weight

        // Simple loop that will execute hell amount of times. 'Step' is number of the stage.
        for (int step = 1; step <= TOTAL_STEPS; step++) {
            /*
             * This is not the weight calculation formula.
             *
             * this is a tiny experiment to cause learningRate explosion with high learning rate
             * that pushes towards zero. The higher the number the stronger the push will be.
             *
             * - How does it work?
             *      This is the main line. Each time it takes 'w', it subtracts a certain
             *      amount from it and assigns the result back to 'w'. The amount subtracted
             *      is equal to the learning rate multiplied by two, multiplied by 'w' itself.
             *
             * - Why it explodes?
             *      let's simplify these lines: (value 2 comes from the slope of the w*w curve)
             *          w = w - learningRate * 2 * w
             *          w = w * (1 - 2 * learningRate)
             *
             *          learningRate 0.1 -> factor  0.8  -> 1, 0.8, 0.64, ... shrinks to 0
             *          learningRate 1.0 -> factor -1.0  -> 1, -1, 1, -1, ... never settles
             *          learningRate 1.1 -> factor -1.2  -> 1, -1.2, 1.44, -1.73, ... grows forever[1]
             *
             * [1]: In fact, it continues until the number exceeds the capacity of a `double`,
             *      becoming `Infinity` and subsequently `NaN`.
             */
            w = w - learningRate * 2 * w;

            // Print only some steps, 5000 lines would flood the terminal.
            if (step % PRINT_EVERY == 0) {
                System.out.println("step " + step + " w = " + w);
            }
        }
    }

    public static void main(String[] args) {
        explode(1.1);
    }
}
