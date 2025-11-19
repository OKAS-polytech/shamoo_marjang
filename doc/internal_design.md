# 内部設計書

## 1. 概要
本ドキュメントは、CUI麻雀アプリケーションの内部設計を定義する。

## 2. パッケージ構成
- `model.data`: 麻雀のデータモデルを格納するパッケージ。
  - `Tile.java`: 牌を表すクラス。
  - `Hand.java`: 手牌を表すクラス。
  - `Wall.java`: 壁牌（山）を表すクラス。
- `model.logic`: 麻雀のビジネスロジックを格納するパッケージ。
  - `GameController.java`: ゲームの進行を管理するクラス。
  - `WinLogic.java`: 和了判定を行うクラス。
- `cui`: CUIの表示と入力を担当するクラスを格納するパッケージ。
  - `Main.java`: アプリケーションのエントリーポイント。

## 3. クラス設計

### 3.1. `model.data.Tile`
- **フィールド**:
  - `type`: 牌の種類（萬子、筒子、索子、字牌）
  - `number`: 牌の数（1-9）
- **メソッド**:
  - `toString()`: 牌の文字列表現を返す。

### 3.2. `model.data.Hand`
- **フィールド**:
  - `tiles`: 手牌のリスト (`List<Tile>`)
- **メソッド**:
  - `add(Tile tile)`: 手牌に牌を追加する。
  - `remove(int index)`: 指定されたインデックスの牌を捨てる。
  - `sort()`: 手牌をソートする。

### 3.3. `model.data.Wall`
- **フィールド**:
  - `tiles`: 壁牌のリスト (`List<Tile>`)
- **メソッド**:
  - `shuffle()`: 壁牌をシャッフルする。
  - `draw()`: 壁牌から1枚ツモる。

### 3.4. `model.logic.GameController`
- **フィールド**:
  - `hand`: プレイヤーの手牌 (`Hand`)
  - `wall`: 壁牌 (`Wall`)
- **メソッド**:
  - `startGame()`: ゲームを開始する。
  - `drawTile()`: 牌をツモる。
  - `discardTile(int index)`: 牌を捨てる。

### 3.5. `model.logic.WinLogic`
- **メソッド**:
  - `isWin(Hand hand)`: 手牌が和了形か判定する。
  - `calculateScore(Hand hand)`: 和了役と点数を計算する。

### 3.6. `cui.Main`
- **メソッド**:
  - `main(String[] args)`: ゲームのメインループを処理する。

## 4. シーケンス図

```mermaid
sequenceDiagram
    participant Main
    participant GameController
    participant Wall
    participant Hand
    participant WinLogic

    Main->>GameController: startGame()
    GameController->>Wall: shuffle()
    GameController->>Wall: draw()
    loop 13回
        Wall-->>GameController: tile
        GameController->>Hand: add(tile)
    end

    loop ゲーム終了まで
        Main->>GameController: drawTile()
        GameController->>Wall: draw()
        Wall-->>GameController: tile
        GameController->>Hand: add(tile)

        Main->>GameController: discardTile(index)
        GameController->>Hand: remove(index)

        GameController->>WinLogic: isWin(hand)
        WinLogic-->>GameController: boolean
    end

    GameController->>WinLogic: calculateScore(hand)
    WinLogic-->>GameController: score
    GameController-->>Main: score
```
