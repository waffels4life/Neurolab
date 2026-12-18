package org.neurolab.singleNeuron;

public final class LearningRateObserver {
    public void observe() {
        double w = 1.0;                 // The number we want to reduce to zero acts as a weight here
        double learningRate = 0.01;     // We could call this the 'first step'
        double maxRate = 1.0;           // the dumb observer and limiter
        double previousLoss = w * w;    // The severity of the current situation

        for (int step = 1; step <= 30; step++) {
            /*
             * - How it works:
             *      First we take an experimental step. nothing has changed and the value of
             *      'w' has not been modified. This allows us to test the coordinate value to
             *      determine if the new value is any better in compare the previous value.
             *
             *      if it was better:
             *          1. we accept the new value and put it in 'w'.
             *          2. We will keep the new 'bad' as the next benchmark.
             *          3. We increase the rate by 50%, but `Math.min` prevents it from exceeding the upper limit.
             *
             *      else: 'w' is not touched—meaning the step is canceled—and the rate is halved.
             */
            double candidate = w - learningRate * 2 * w;
            double newLoss = candidate * candidate;

            if (newLoss < previousLoss) {
                w = candidate;
                previousLoss = newLoss;
                learningRate = Math.min(learningRate * 1.5, maxRate);
            }
            else {
                learningRate = learningRate / 2;
            }

            System.out.println("step " + step + " w = " + w + " rate = " + learningRate);
            /*
             * Possible outcome:
             *
             *      step  rate used  candidate  decision  rate after
             *      1     0.01       0.98       accept    0.015
             *      5     0.051      0.761      accept    0.076
             *      9     0.256      0.160      accept    0.384
             *      10    0.384      0.037      accept    0.577
             *      11    0.577     -0.006      accept    0.865
             *      12    0.865      0.004      accept    1.0 (capped)
             *      13    1.0       -0.004      reject    0.5
             *      14    0.5        0.0        accept    0.75
             *      15    0.75       0.0        reject    0.375
             */
        }
    }
}
