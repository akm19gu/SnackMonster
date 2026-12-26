package otsumami.controller;

import java.util.Random;
import java.util.Scanner;

import otsumami.model.character.Chocora;
import otsumami.model.character.Edamamen;
import otsumami.model.character.Karaagen;
import otsumami.model.character.SnackMonster;
import otsumami.model.skill.Move;


public class Game {
	
//	Mainが直接参照するメソッド「start()」は一番最後に記述。

    // 入力チェック用
    static int readChoice(Scanner sc, int max) {

        while (true) {

            // 入力を文字列として受け取る
            String input = sc.nextLine();

            // 1からmaxまでの番号と比較
            for (int i = 1; i <= max; i++) {

                if (input.equals("" + i)) {
                    return i;
                }
            }

            // 一致する番号がなければ再入力
            System.out.println("1〜" + max + "の番号を選ぶのじゃ！");
        }
    }

//    ゲーム開始時、おつモンを一体選ぶためのメソッド
		SnackMonster selectPlayer(Scanner sc) {
		

		    while (true) {		    	
		        System.out.println("オオキドリア博士：この中から一匹、選ぶのじゃ！");
		        System.out.println("1. エダマメン");
		        System.out.println("2. カラアゲン");
		        System.out.println("3. チョコラ");
		        System.out.println("4. おつモン図鑑（説明を見る）");
		
		        int choice = readChoice(sc, 4);
		
		        // 図鑑を表示して選択画面に戻る
		        if (choice == 4) {
		            showMonsterInfo();
		            continue;
		        }
		
		        SnackMonster player;
		
		        if (choice == 1) {
		            player = new Edamamen();
		
		        } else if (choice == 2) {
		            player = new Karaagen();
		
		        } else {
		            player = new Chocora();
		        }
		
		        System.out.println("選んだおつモン：" + player.getName());
		
		        return player;
		    }
		}
		
//	キャラ選択で「おつモン図鑑」を開いた際の、キャラ紹介メソッド
			void showMonsterInfo() {
			
			    System.out.println("===== おつモン図鑑（説明） =====");
			    
			    System.out.println("おつモンは、ラウンド（ターン）制バトルシミュレーションゲームです。");
			    pause();
			    System.out.println("全3ラウンドで技を出し合い、どちらがより美味しいおつまみになれるかを競います。");
			    System.out.println("技は基本的に自分を美味しくしますが、");
			    System.out.println("相手を妨害するものもあります。");
			    pause();
			    System.out.println("ものによっては、相手に使うと、");
			    pause();
			    System.out.println("相手が美味しくなってしまうものもあります。");
			    pause();
			    System.out.println("よく考えて使いましょう！");
			    pause();
			    System.out.println();
			
			    System.out.println("【エダマメン】");
			    System.out.println("タイプ：塩");
			    System.out.println("特徴：自己強化型");
			    System.out.println("自分のおいしさを高めるのが得意！");
			    System.out.println("必殺技：絶妙な塩ゆで…自分をとっても美味しくする");
			
			    System.out.println();
			    pause();
			    System.out.println();
			    
			    System.out.println("【カラアゲン】");
			    System.out.println("タイプ：揚げ");
			    System.out.println("特徴：妨害型");
			    System.out.println("相手の味を台無しにして勝利を狙う！");
			    System.out.println("必殺技：ウスターソースをかける…ソースの濃ゆ～い味がすべてを台無しにする");
			
			    System.out.println();
			    pause();
			
			    System.out.println();
			    System.out.println("【チョコラ】");
			    System.out.println("タイプ：スイーツ");
			    System.out.println("特徴：逆転型");
			    System.out.println("劣勢からの大逆転が得意！");
			    System.out.println("必殺技：テンパリング");
			    System.out.println("ギャンブル技：禁断のカカオ…美味しくなるかは運しだい☆");
			    System.out.println();
			    pause();
			
			    System.out.println();
			    System.out.println("===== 選択画面に戻る =====");
			}


//	相手のおつモンを選出するメソッド
    SnackMonster selectEnemy(SnackMonster player, Random rand) {

//    	乱数を生成し、選ばれなかったおつモンをニブイチで選出
//    	プレイヤーが...であれば、という形で乱数をあてはめて抽選する
        int enemyChoice = rand.nextInt(2);

        SnackMonster enemy;

        if (player.getName().equals("エダマメン")) {
            if (enemyChoice == 0) {
                enemy = new Karaagen();
            } else {
                enemy = new Chocora();
            }
        } else if (player.getName().equals("カラアゲン")) {
            if (enemyChoice == 0) {
                enemy = new Edamamen();
            } else {
                enemy = new Chocora();
            }
        } else {
            if (enemyChoice == 0) {
                enemy = new Edamamen();
            } else {
                enemy = new Karaagen();
            }
        }

        System.out.println("今回の対戦相手は……");

        try {
            Thread.sleep(2000); // 2秒待機
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(enemy.getName() + "じゃ！！");

        return enemy;
    }

//    プレイヤーのターンの流れと行動を規定するメソッド
    void playerTurn(
            Scanner sc,
            SnackMonster player,
            SnackMonster enemy,
            Battle battle) {

        // プレイヤーのターン
        System.out.println(player.getName() + "の技を選べ！");

//        技の番号を1から始める
		int number = 1;
		
//		技をリストから要素として取り出す
//		labelを定義（ex. "1. 追いショコラ"）
		for (Move move : player.getMoves()) {
		    String label = number + ". " + move.getName();
		    
//		    specialUsedがtrueであれば、必殺技を使用済みで表示
		    if (move.isSpecial()) {		
		        if (player.isSpecialUsed()) {
		            label += "（使用済み）";
		        } else {
		            label += "（必殺技・1回）";
		        }
		    }
		
//		    そうでなければ技名を普通に表示
		    System.out.println(label);
		
		    number += 1;
		}


        // 入力を受け取る
        Move selectedMove;
        while (true) {
//        	static int readChoice(Scanner sc, int max)より
            int moveChoice = readChoice(sc, player.getMoves().length);
//            要素数なので受け取った入力からmoveChoiceから-1する必要がある
            selectedMove = player.getMoves()[moveChoice - 1];
            if (!selectedMove.isSpecial() || !player.isSpecialUsed()) {
                break;
            }
            System.out.println("その必殺技はもう使い切ったのじゃ！ 選び直すのじゃ！");
        }

        System.out.println("選んだ技：" + selectedMove.getName());

        // 技の対象を決める
        SnackMonster target;

        if (selectedMove.isSelfOnly()) {

            // 自分専用技なら自動的に自分を対象にする
            target = player;

       /*     今回はおつモンが3匹のため以下の処理を記述してあるが、おつモンが増えた場合は「妨害技かどうか」
            あるいは、技の対象を定めたパラメータを設定し、selfOnlyを含めてまとめる必要がある */
        } else if (selectedMove.getName().equals("ウスターソースをかける")) {

            // 妨害型の必殺技は相手が対象
            target = enemy;

        } else {

            // 自分専用でなければ対象を選ぶ
            System.out.println("誰に技を使うのじゃ？");
            System.out.println("1. 自分に使う");
            System.out.println("2. 相手に使う");

            int targetChoice = readChoice(sc, 2);

            if (targetChoice == 1) {
                target = player;
            } else {
                target = enemy;
            }
        }

        battle.useMove(player, target, enemy, selectedMove);
    }

    
    void showResult(SnackMonster player, SnackMonster enemy) {
        // 最終結果を表示
        System.out.println("===== バトル終了 =====");
        System.out.println(player.getName() + "の最終おいしさ：" + player.getTasteScore() + "点");
        System.out.println(enemy.getName() + "の最終おいしさ：" + enemy.getTasteScore() + "点");

        if (player.getTasteScore() > enemy.getTasteScore()) {
            System.out.println(player.getName() + "の勝利！");
            System.out.println("オオキドリア博士：おめでとう！ " + player.getName() + "は最高のおつまみじゃのう！");
        } else if (player.getTasteScore() < enemy.getTasteScore()) {
            System.out.println(enemy.getName() + "の勝利！");
            System.out.println("オオキドリア博士：残念！ 次はもっとおいしくなるように頑張るのじゃ！");
        } else {
            System.out.println("引き分け！");
            System.out.println("オオキドリア博士：あいこじゃな！こういうこともあるのう！");
        }
    }

    // 処理の区切りを表示し、1.5秒待機する
    void pause() {

        System.out.println("------------------------------");

        try {
            Thread.sleep(1500); // 1500ミリ秒 = 1.5秒
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

//Mainクラスからこのメソッドが呼び出され、ゲーム開始（ゲーム進行を管理するメソッドです）
//    while trueのあいだ、おつモン選択→敵の抽選→おつモンバトル→再プレイするか質問を繰り返す
public void start() {

    Scanner sc = new Scanner(System.in);
    Random rand = new Random();
    
	System.out.println("オオキドリア博士：おつモンへようこそ！");

    // ゲーム全体を繰り返す
    while (true) {

        // おつモン選択
        SnackMonster player = selectPlayer(sc);
        pause();

        // 敵の抽選
        SnackMonster enemy = selectEnemy(player, rand);
        pause();

        System.out.println("おつモンバトル開始！");
        System.out.println("------------------------------");

        // バトル本編をインスタンス化
        Battle battle = new Battle();

        // 3ラウンドでループ
        for (int round = 1; round <= 3; round++) {

            System.out.println("===== 第" + round + "ラウンド =====");

            // プレイヤーの行動
            playerTurn(sc, player, enemy, battle);
            pause();

            // 敵の行動
            battle.enemyTurn(enemy, player, rand, round);
            pause();

            // ラウンド終了
            System.out.println("===== 第" + round + "ラウンド終了 =====");
            System.out.println(player.getName() + "：" + player.getTasteScore() + "点");
            System.out.println(enemy.getName() + "：" + enemy.getTasteScore() + "点");

            pause();
        }

        // 最終結果
        showResult(player, enemy);

        // 再プレイするか選択
        System.out.println();
        System.out.println("続けますか？");
        System.out.println("1. もう一回");
        System.out.println("2. ゲームを終了する");

        int choice = readChoice(sc, 2);

        if (choice == 1) {
            System.out.println("オオキドリア博士：新しいバトルの始まりじゃ！");
            pause();
            continue;
        } else {
            System.out.println("オオキドリア博士：今日はお腹いっぱいじゃの！また遊びに来るのじゃ！");
            break;
        	}
    	}
	}
}