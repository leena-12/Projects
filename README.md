# Projects

Some small programs I wrote while learning programming. Each project has its own folder and runs on its own.

## Projects

| Project | Language | What it does |
|---|---|---|
| [Stone Paper Scissor Game](Python/Stone%20Paper%20Scissor%20Game) | Python | Command-line game where you play Stone Paper Scissor against the computer |

## Stone Paper Scissor Game

You pick a move, the computer picks one at random, and the program tells you whether you won, lost or drew.

**Features**

- The computer's move is chosen randomly
- Shows both your choice and the computer's choice
- Announces a win, loss or draw using the standard rules: Stone beats Scissor, Scissor beats Paper, Paper beats Stone
- Handles invalid input (letters, or numbers other than 1, -1 and 0) without crashing

**How to play**

Enter `1` for Stone, `-1` for Paper, or `0` for Scissor.

```
Enter your choice (1 for Stone, -1 for Paper, 0 for Scissor): 1
You chose Stone.
Computer chose Scissor.
Congratulations, you win!
```

**How to run**

1. Install Python 3 from [python.org](https://www.python.org/downloads/).
2. Open a terminal in the repo folder.
3. Run:

```
cd "Python/Stone Paper Scissor Game"
python main.py
```

**Concepts used:** the `random` module, dictionaries, conditionals, and input handling with `try` / `except`.

## Repo structure

```
Projects/
├── Python/
│   └── Stone Paper Scissor Game/
│       └── main.py
├── .gitignore
└── README.md
```

## About me

I'm Leena Kinkar, a B.Tech Computer Science student at J D College of Engineering & Management, Nagpur. I'm building my programming and problem-solving skills, and this repo is where I keep what I build.

GitHub: [github.com/leena-12](https://github.com/leena-12) | LinkedIn: [your LinkedIn link]
