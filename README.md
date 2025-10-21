# janken-cli-java

じゃんけんゲームのCLIアプリケーション（Java版）

## 概要

コマンドラインで遊べるシンプルなじゃんけんゲームです。CPUと対戦し、複数回のゲームを通じて勝率を競います。

## 機能

- ゲーム回数の設定
- プレイヤー vs CPU の対戦
- 各ラウンドの勝敗判定
- 最終結果の表示（勝利数、敗北数、引き分け数、勝率）

## 必要要件

- Java Development Kit (JDK) 8以降
- コンソール環境

## インストールと実行

### コンパイル

```bash
javac Janken.java
```

### 実行

```bash
java Janken
```

## 使い方

1. プログラムを起動すると、遊ぶ回数の入力を求められます
2. 1以上の整数を入力してください
3. 各ラウンドで以下の選択肢から選んでください：
   - `1`: グー
   - `2`: チョキ
   - `3`: パー
4. すべてのラウンドが終了すると、結果が表示されます

## ゲームの流れ

```
遊ぶ回数を入力してください: 3
3回ゲームを行います。
--------------------
1回戦目です。
1:グー, 2:チョキ, 3:パー： 1
CPU：チョキ
勝ち
--------------------
2回戦目です。
1:グー, 2:チョキ, 3:パー： 2
CPU：グー
負け
--------------------
3回戦目です。
1:グー, 2:チョキ, 3:パー： 3
CPU：パー
引き分け
--------------------
ゲーム終了
総ゲーム数：3
勝利数：1
敗北数：1
引き分け数：1
勝率：33.33333333333333%
```

## プログラム構造

### 主要メソッド

- `startGame()`: ゲーム回数の入力を受け付ける
- `playGame(int gameTimes)`: ゲームのメインループ
- `inputPlayerHand()`: プレイヤーの手を入力
- `generateCpuHand()`: CPUの手をランダムに生成
- `handsJudge(int playerHand, int cpuHand)`: 勝敗を判定
- `displayResults(...)`: 最終結果を表示
- `calculateWinRate(...)`: 勝率を計算

## ライセンス

このプロジェクトはオープンソースです。

---

# janken-cli-java (English)

A command-line Rock-Paper-Scissors game written in Java.

## Overview

A simple Rock-Paper-Scissors game that runs in the terminal. Play multiple rounds against the CPU and track your win rate.

## Features

- Configurable number of game rounds
- Player vs CPU gameplay
- Win/loss/draw tracking for each round
- Final statistics display (wins, losses, draws, win rate)

## Requirements

- Java Development Kit (JDK) 8 or higher
- Console environment

## Installation and Execution

### Compile

```bash
javac Janken.java
```

### Run

```bash
java Janken
```

## How to Play

1. When the program starts, you'll be prompted to enter the number of rounds
2. Enter an integer greater than or equal to 1
3. For each round, choose from:
   - `1`: Rock (グー)
   - `2`: Scissors (チョキ)
   - `3`: Paper (パー)
4. After all rounds are complete, the final results will be displayed

## Game Rules

- Rock beats Scissors
- Scissors beats Paper
- Paper beats Rock
- Same choices result in a draw

## License

This project is open source.
