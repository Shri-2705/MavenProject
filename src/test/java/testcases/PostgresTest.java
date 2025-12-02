package testcases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PostgresTest {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/testDB";
		String user = "postgres";
		String password = "root";
		try {

			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("Connected sucessfully to PostgreSQL!");

			Statement stmt = conn.createStatement();

			String sql = "SELECT * FROM employee";
			ResultSet rs = stmt.executeQuery(sql);

			System.out.println("Employee Table Data:");
			System.out.println("------------------------------------------");
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				double salary = rs.getDouble("salary");

				System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
			}
			conn.close();
			System.out.println("Connection Closed...");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}