package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[]{0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */

	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for(int i = 0; i < coefficients.length; i++){
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int res = 0;
		for(int i = 0; i < coefficients.length; i++){
			if(coefficients[i] != 0){
				res = i;
			}
		}
		return res;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if(n > getDegree()){
			return 0.0f;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(n >= coefficients.length){
			double[] res = new double[n+1];
			for(int i = 0; i < coefficients.length; i++){
				res[i] = coefficients[i];
			}
			coefficients = res;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int len = Math.max(getDegree(), polynomial.getDegree()) + 1;
		double[] res = new double[len];
		for(int i = 0; i < len; i++){
			if(i > getDegree()){
				res[i] = polynomial.getCoefficient(i);
			}
			else if (i > polynomial.getDegree()){
				res[i] = coefficients[i];
			} else {
				res[i] = coefficients[i] + polynomial.getCoefficient(i);
			}
		}
		return new Polynomial(res);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] res = new double[coefficients.length];
		for(int i = 0; i < coefficients.length; i++){
			res[i] = coefficients[i] * a;
		}
		return new Polynomial(res);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res = 0;
		for(int i = 0; i < coefficients.length; i++){
			res+= coefficients[i] * Math.pow(x,i);
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if(coefficients.length <= 1){
			return new Polynomial();
		}
		double[] res = new double[coefficients.length-1];
		for(int i = 0; i < coefficients.length-1; i++){
			res[i] = (i+1) * coefficients[i+1];
		}
		return new Polynomial(res);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial der1 = getFirstDerivation();
		Polynomial der2 = der1.getFirstDerivation();
		return der1.computePolynomial(x) == 0 && der2.computePolynomial(x)!=0;
	}
}
