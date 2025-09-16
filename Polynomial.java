class Polynomial {
   private double [] coefficients;

   public Polynomial() {
    this.coefficients = new double[] {0.0};
   }

   public Polynomial(double [] polynomial) {
    coefficients = polynomial;
   }

   public Polynomial add(Polynomial polynomial) {
    int maxLen = Math.max(this.coefficients.length, polynomial.coefficients.length);
    
    double[] result = new double[maxLen];

    for (int i = 0; i < maxLen; i++) {
        double a;
        double b;

        if (i < this.coefficients.length) {
            a = this.coefficients[i];
        }
        else {
            a = 0;
        }

        if (i < polynomial.coefficients.length) {
            b = polynomial.coefficients[i];
        }
        else {
            b = 0;
        }
        result[i] = a + b;
    }
    return new Polynomial(result);

   }

   public double evaluate(double input) {
    double value = 0.0;

    for(int i = 0; i < coefficients.length; i++) {
        value += coefficients[i] * Math.pow(input,i);
    }

    return value;
   }

   public boolean hasRoot(double input) {
    return evaluate(input) == 0.0;
   }

}