
package ex3;

public class Expression {

	private char op;

	private Expression left;

	private Expression right;

	private int constant;

	public Expression(int constant) {
		this.op = 'c';
		this.constant = constant;
	}

	public Expression(char op, Expression left, Expression right) {
		this.op = op;
		this.left = left;
		this.right = right;
	}

	public int evaluate() {
		switch (op) {
			case 'c':
				return evaluateConstant();
			case '+':
				return evaluateAddition();
			case '-':
				return evaluateSubtraction();
			case '*':
				return evaluateMultiplication();
			case '/':
				return evaluateDivision();
			default:
				throw new IllegalStateException("Unknown operator: " + op);
		}
	}

	private int evaluateConstant() {
		return constant;
	}

	private int evaluateAddition() {
		return left.evaluate() + right.evaluate();
	}

	private int evaluateSubtraction() {
		return left.evaluate() - right.evaluate();
	}

	private int evaluateMultiplication() {
		return left.evaluate() * right.evaluate();
	}

	private int evaluateDivision() {
		return left.evaluate() / right.evaluate();
	}
}
