# Agent skill

`skills/iris-ui/` is an Agent Skill: a folder with a `SKILL.md` that an AI coding agent loads when a task
matches its description. This one teaches an agent how to build screens with the Iris kit the way this repository does it: which
component to take for a need, how a page is put together, how touch, motion and haptics are meant to behave, and what must not be done
(Material widgets in an Iris screen, hard-coded colors, a bounce when a page opens, APIs above Android 8).

It was written for this kit and for this app's code base. It does not describe, copy or link any other library.

## What is in it

| File | Contents |
| --- | --- |
| [`SKILL.md`](../skills/iris-ui/SKILL.md) | When to use it, the rules, the workflow and the pitfalls (short, it is read every time) |
| [`references/setup.md`](../skills/iris-ui/references/setup.md) | Gradle, `IrisApp`, edge-to-edge, which package holds what |
| [`references/components.md`](../skills/iris-ui/references/components.md) | Which component for which need, by module |
| [`references/screens.md`](../skills/iris-ui/references/screens.md) | The usual screens: settings list, list with add button and pill, pages, forms, player, chat |
| [`references/feel.md`](../skills/iris-ui/references/feel.md) | Touch, motion, scrolling, haptics, glass |
| [`references/compat.md`](../skills/iris-ui/references/compat.md) | What needs which Android version and how to build effects that work on Android 8 |

The skill does not repeat what the code and the generated [API reference](api/README.md) already say; it points to them.

## Installing it

Copy the folder `skills/iris-ui` into the skills folder of your agent. For Claude Code that is `.claude/skills/iris-ui` in your
project (or `~/.claude/skills/iris-ui` for every project). In this repository you can also point the agent at the folder directly.
After that the agent loads it on its own when you ask for an Iris screen or component.

## Keeping it right

The skill is part of the kit. When a component is added, renamed or removed, change `references/components.md` in the same commit;
the signatures themselves are not copied into it (they live in `docs/api`, which `java tools/docs/DocGen.java` regenerates).
