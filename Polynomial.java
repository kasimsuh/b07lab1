import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;



class Polynomial {
   public double [] coefficients;
   public int [] exponents;

   public Polynomial() {
    this.coefficients = null;
    this.exponents = null;

   }

   public Polynomial(double [] polynomial, int [] exponents) {
    coefficients = polynomial;
    this.exponents = exponents;
   }

   public Polynomial(File file) throws FileNotFoundException {
    Scanner input = new Scanner(file);
    String line = input.nextLine();
    input.close();

    String[] terms = line.split("(?=[+-])");

    int[] tempExps = new int[terms.length];
    double[] tempCoeffs = new double[terms.length];
    int size = 0;

    for (String t : terms) {
        if (t.isEmpty()) continue;

        double coeff;
        int exp;

        int xPos = t.indexOf('x');
        if (xPos >= 0) {
            String cPart = t.substring(0, xPos);
            String ePart = t.substring(xPos + 1);

            if (cPart.equals("") || cPart.equals("+")) {
                coeff = 1.0;
            }
            else if (cPart.equals("-")) {
                coeff = -1.0;
            }
            else {
                coeff = Double.parseDouble(cPart);
            }

            if (ePart.equals("")) {
                exp = 1;
            }
            else {
                exp = Integer.parseInt(ePart);
            } 
        }   else {
                coeff = Double.parseDouble(t);
                exp = 0;
            }
            tempCoeffs[size] = coeff;
            tempExps[size] = exp;
            size++;
        }
        this.coefficients = new double[size];
        this.exponents = new int[size];

        for (int i = 0; i < size; i++) {
            this.coefficients[i] = tempCoeffs[i];
            this.exponents[i] = tempExps[i];
        }
    }


   public Polynomial add(Polynomial polynomial) {
    double [] tempCoeffs = new double[this.coefficients.length + polynomial.coefficients.length];
    int [] tempExps = new int[this.coefficients.length + polynomial.coefficients.length];
    int size = this.coefficients.length;

    System.arraycopy(this.coefficients, 0, tempCoeffs, 0,  this.coefficients.length);
    System.arraycopy(this.exponents, 0, tempExps, 0, this.exponents.length);

    for (int j = 0; j < polynomial.coefficients.length; j++) {
        boolean found = false;

        for (int k = 0; k < size ; k++) {
            if (polynomial.exponents[j] == tempExps[k]) {
                tempCoeffs[k] += polynomial.coefficients[j];
                found = true;
                break;
            }
        }
        if (!found) {
            tempCoeffs[size] = polynomial.coefficients[j];
            tempExps[size] = polynomial.exponents[j];
            size++;
        }
    }

    double[] resultCoeffs = new double[size];
    int[] resultExps = new int[size];

    for (int j = 0; j < size; j++) {
        resultCoeffs[j] = tempCoeffs[j];
        resultExps[j] = tempExps[j];
    }
    return new Polynomial(resultCoeffs, resultExps);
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

   public Polynomial multiply(Polynomial other) {
    double [] tempCoeffs = new double[this.coefficients.length + other.coefficients.length];
    int [] tempExps = new int[this.coefficients.length + other.coefficients.length];
    int size = 0;

    for (int j = 0; j < other.coefficients.length; j++) {
        for (int i = 0; i < this.coefficients.length; i++) {
            int newExp = this.exponents[i] + other.exponents[j];
            double newCoeff = this.coefficients[i] * other.coefficients[j];

            boolean found = false;

            for (int k = 0; k < size; k++) {
                if (tempExps[k] == newExp) {
                    found = true;
                    tempCoeffs[k] += newCoeff;
                    break;
                }
            }
            if (!found) {
                tempCoeffs[size] = newCoeff;
                tempExps[size] = newExp;
                size++;
            }
        }

    }

    double[] resultCoeffs = new double[size];
    int[] resultExps = new int[size];

    for (int i = 0; i < size; i++) {
        resultCoeffs[i] = tempCoeffs[i];
        resultExps[i] = tempExps[i];
    }

    return new Polynomial(resultCoeffs, resultExps);
   }

   public void saveToFile(String filename) throws IOException{
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < coefficients.length; i++) {
        double coeff = coefficients[i];
        int exp = exponents[i];

        if (coeff == 0) continue;

        if (i == 0) {
            if (coeff == 1.0 && exp != 0) {
                
            } else if (coeff == -1.0 && exp != 0) {
                sb.append("-");
            } else {
                sb.append((int) Math.floor(coeff));
            }
        } else {
            if (coeff > 0) sb.append("+");
            if (coeff == 1.0 && exp != 0) {
                // omit "1"
            } else if (coeff == -1.0 && exp != 0) {
                sb.append("-");
            } else {
                sb.append((int) Math.floor(coeff));
            }
        }

        if (exp != 0) {
            sb.append("x");
            if (exp != 1) {
                sb.append(exp);
            }
        }
    }

    FileWriter writer = new FileWriter(filename);
    writer.write(sb.toString());
    writer.close();
}
    
   }
