package jp.co.f1.study.bms_db;

import java.util.ArrayList;

import jp.co.f1.study.common.KeyIn;

public class BmsFunctionDB {

	ArrayList<Book> bookList = new ArrayList<Book>();

	KeyIn objKeyIn = new KeyIn();
	BookDAO objDao = new BookDAO();
	BookDAO bookDao = new BookDAO();
	
	//menu一覧
	public void displayMenu() {

		System.out.println("  ***書籍管理MENU***");
		System.out.println(" 1.登録");
		System.out.println(" 2.削除(Ver.2.0で実装)");
		System.out.println(" 3.変更(Ver.2.0で実装)");
		System.out.println(" 4.一覧");
		System.out.println(" 9.終了");
		System.out.println("--------------------");
	}

	//番号選択
	public int selectFunctionFromMenu() {

		int menuNum = objKeyIn.readInt("番号を選択してください⇒");

		// 選択番号で各機能の処理ファイルを呼び出す
		switch (menuNum) {
		case 1:
			//登録機能呼び出し
			addFunction();
			break;
		case 2:
			System.out.println("selectFunctionFromMenuクラスの中で「2. 削除」が選択されました。\n");
			break;
		case 3:
			System.out.println("selectFunctionFromMenuクラスの中で「3. 変更」が選択されました。\n");
			break;
		case 4:
			//一覧機能呼び出し
			listFunction();
			break;
		case 9:
			//終了メッセージの表示
			System.out.println("\n**処理を終了しました**");
			break;
		default:
			//メニュー番号以外
			System.out.println("Menu番号の数値を入力してください。\n");
			break;
		}

		return menuNum;

	}

	//一覧機能
	private void listFunction() {

		//登録済の情報を引き出す
		bookList = objDao.selectAll();
		//上記を表示
		bookListDisplay();

	}

	//登録情報表示
	private void bookListDisplay() {

		Book book = new Book();

		// 機能タイトル表示
		System.out.println("\n ***書籍一覧***");
		System.out.println("No.\tisbn\ttitle\tprice");
		System.out.println("----------------------------------");

		// データの数だけ表示する
		for (int i = 0; i < bookList.size(); i++) {
			// 配列から順番取り出しBook型の変数に格納
			book = bookList.get(i);

			//各データを取り出して表示する
			System.out.println((i + 1) + "." + "\t" + book.getIsbn() 
											+ "\t" + book.getTitle() 
											+ "\t" + book.getPrice());
		}
		System.out.println("----------------------------------\n");

	}

	//登録機能
	private void addFunction() {
		// 変数宣言
		String isbn = null;
		String title = null;
		int price = 0;
		
		//文字入力まとめ
		String isbnMsg = "【ISBN】⇒";
		String titleMsg = "【タイトル】⇒";
		String priceMsg = "【価格】⇒";
		
		// 書籍一覧取得
		bookList = bookDao.selectAll();
		
		
		Book book = new Book();
		System.out.println("***書籍情報登録***");
		System.out.println("ISBNを入力して下さい。");
		while (true) {
			isbn = objKeyIn.readKey(isbnMsg);
			// 空白チェック
			if (isbn.equals("")) {
				System.out.println("空文字が入力されました。ISBNを入力して下さい！");
				continue;
			}
			// ISBN重複チェックとbookオブジェクトの格納
			book = bookDao.selectByIsbn(isbn);
			if (book.getIsbn() != null) {
				System.out.println("入力ISBNは既に登録されています：" + isbn);
				continue;
			}

			// ISBN格納
			book.setIsbn(isbn);
			break;
		}
		
		System.out.println("タイトルを入力してください。");
		title = objKeyIn.readKey(titleMsg);;
		
		System.out.println("価格を入力してください。");
		price = objKeyIn.readInt(priceMsg);
		
		//Title,Price格納
		book.setTitle(title);
		book.setPrice(price);
		
		//Insertメソッド呼び出し
		objDao.insert(book);
		
		System.out.println("\n***登録済書籍情報***");
		System.out.println("isbn \t title \t price");
		System.out.println("---------------------------");
		System.out.println(book.getIsbn() + "\t" + book.getTitle() + "\t" + book.getPrice());
		System.out.print("---------------------------");
		
		System.out.println("\n上記書籍が登録されました。");
		System.out.println();
	}

}