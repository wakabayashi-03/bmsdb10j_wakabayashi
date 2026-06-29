/*
 * プログラム名：書籍管理システムDB版 Ver2.0
 * プログラムの説明：メニュー画面、一覧機能、登録機能の実装とエラー処理実装
 * 作成者：若林真音
 * 作成日付：2026/05/21
 */




package jp.co.f1.study.bms_db;

public class BmsDBTester {

	public static void main(String[] args) {

		//オブジェクト生成
		BmsFunctionDB bms = new BmsFunctionDB();

	try {
		while (true) {

			//displayMenuを呼び出し
			bms.displayMenu();

			//selectFunctionFromMenuで選んだ番号をmenuNumを入れる
			int menuNum = bms.selectFunctionFromMenu();

			//9番選んだらwhile文を抜け出す
			if (menuNum == 9) {
				break;
			}
		}
	} catch (Exception e) {
		// 処理中に例外が発生した場合、例外の種類とメッセージを出力
		System.out.println(e + "という例外が発生しました。");
	}
	}
}
