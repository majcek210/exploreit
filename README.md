# EXPLOREIT game
A game written in java, it uses my own 3d engine named engijar.
I will see what directions this game goes. It was inspired by minecraft (:

The game is still in early development so there is no main objective yet. Right now you can jump and fly around a small map.

## DOWLOAD
Get the latest build from releases.
> - -windows.zip is bundled with java and can be run only on windows.
> - -jar.zip needs Java 21 or newer can be run or Windows or Linux(x64)

To run the windows version, extract the zip and run the .exe. Your computer might block it unblock it with **right click > properties > unblock**
Your graphics card needs to support OpenGL 3.3

## Controls

| Key | Action |
| --- | --- |
| `W` `A` `S` `D` | Move |
| Mouse | Look around |
| `Space` | Jump |
| `Space` twice | Toggle flying |
| `Space` / `Left Shift` (flying) | Go up / down |
| `Esc` | Quit |

## Build from source

You need JDK 21.

```bash
git clone https://github.com/majcek210/exploreit
cd exploreit
bash gradlew run      # start the game
bash gradlew fatJar   # build build/libs/exploreit.jar
```

On Windows use `gradlew.bat` instead of `bash gradlew`.

### AI USAGE

AI was used for testing before the release and collision system on what I was stuck on.
### NOTE FOR REVIEWERS

Comments are not signs of AI usage just for my better understanding and help (:

---
~ Live,love opensource.
