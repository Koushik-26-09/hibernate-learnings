package spring2;

import org.springframework.expression.ExpressionParser;
import org.springframework.expression.ParseException;
import org.springframework.expression.spel.standard.SpelExpressionParser;

import java.util.Scanner;

import org.springframework.expression.EvaluationException;
import org.springframework.expression.Expression;
//functional programming
//action tags
//custom tags
//collections
public class EvalExpression {
    public static void main(String[] args) {
    	try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter Expression:");
			String userInput =sc.nextLine();

			ExpressionParser parser = new SpelExpressionParser();

			Expression exp = parser.parseExpression(userInput);
			Integer result = exp.getValue(Integer.class);

			System.out.println("Result: " + result);
		} catch (ParseException | EvaluationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
    }
}
