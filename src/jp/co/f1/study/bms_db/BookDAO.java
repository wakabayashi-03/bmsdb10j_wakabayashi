package jp.co.f1.study.bms_db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class BookDAO {

	//接続用の情報をフィールドに定数として定義
	private final static String RDB_DRIVE = "com.mysql.cj.jdbc.Driver";
	private final static String URL = "jdbc:mysql://localhost/mybookdb";
	private static String USER = "root";
	private static String PASS = "root123";

	//データベース接続
	private static Connection getConnection() {
		try {
			//ドライバ読み込み
			Class.forName(RDB_DRIVE);
			//ドライバ接続
			Connection con = DriverManager.getConnection(URL, USER, PASS);
			return con;
		} catch (Exception e) {
			throw new IllegalStateException(e);
		}
	}

	//登録情報を一列ずつ検索
	public ArrayList<Book> selectAll() {

		Connection con = null;
		Statement smt = null;

		ArrayList<Book> BookList = new ArrayList<Book>();

		try {
			con = getConnection();
			smt = con.createStatement();

			String sql = "SELECT isbn, title, price FROM bookinfo ORDER BY isbn";

			ResultSet rs = smt.executeQuery(sql);

			while (rs.next()) {
				Book bookInfo = new Book();
				bookInfo.setIsbn(rs.getString("isbn"));
				bookInfo.setTitle(rs.getString("title"));
				bookInfo.setPrice(rs.getInt("price"));
				BookList.add(bookInfo);
			}
		} catch (Exception e) {
			throw new IllegalStateException(e);
		} finally {
			if (smt != null) {
				try{smt.close();}catch(SQLException ignore){}
			}
			if (con != null) {
				try{con.close();}catch(SQLException ignore){}
			}
		}
		return BookList;
	}

	//データベースに登録
	public void insert(Book book){
		 
		  Connection con = null;
		  Statement smt = null;
		 
		  try{
			  String sql = "INSERT INTO bookinfo VALUES('" + book.getIsbn()
			  +"','" + book.getTitle() + "'," + book.getPrice() + ")";
			  
			  con = getConnection();
			  smt = con.createStatement();
			 
			  smt.executeUpdate(sql);

		  }catch(Exception e){
		    throw new IllegalStateException(e);
		  }finally{
		    if( smt != null ){
		      try{smt.close();}catch(SQLException ignore){}
		    }
		    if( con != null ){
		      try{con.close();}catch(SQLException ignore){}
		    }
		  }
		}
	
	//検索した情報をbookに戻す
	public Book selectByIsbn(String isbn){
		
		  //データベース接続オブジェクトを空で初期化
		  Connection con = null;
		  //SQL実行オブジェクトを空で初期化
		  Statement smt = null;
		  //bookオブジェクト化
		  Book book = new Book();
		 
		  try{
			//SQL文
			String sql = "SELECT isbn,title,price FROM bookinfo WHERE isbn = '" + isbn + "'";
		 
			// getConnection()メソッドをmデータベースへ接続
			con = getConnection();
			//SQL実行用のStatement作成
			smt = con.createStatement();
			
			//SQLを実行しその結果をrsに入れる
			ResultSet rs = smt.executeQuery(sql);
			
			// 取得した結果を配列にBookオブジェクトで格納する
			while (rs.next()) {
				book.setIsbn(rs.getString("isbn"));
				book.setTitle(rs.getString("title"));
				book.setPrice(rs.getInt("price"));
			}
			  
		  }catch(Exception e){
		    throw new IllegalStateException(e);
		  }finally{
		    if( smt != null ){
		        try{smt.close();}catch(SQLException ignore){}
		    }
		    if( con != null ){
		        try{con.close();}catch(SQLException ignore){}
		    }
		  }
		  return book;
		}
	
	
	
	
}