# pirouette
A declarative UI framework for desktop applications, abiding closely by standards set by JavaScript frameworks.

## Included Opt-In Projects
If you'd like more information on each independent projects, there is a link which will take you to each project.

* [Skia for Pirouette](subprojects/skia) - Using Skiko to implement a rendering solution for Pirouette.
* [WGPU for Pirouette]()
* [Venturing](../venturing) - A fully components library for Pirouette. 

> [!NOTE]
> Multiplatform is currently being considered, and may be a later addition based on the requirements made
> in the future. If you'd like to add multiplatform capabilities, please submit a pull request, and I'll see what I can
> do for you.

## Why?
Most of my experience when it comes to making GUIs and user interfaces mainly come from JavaScript frameworks like Svelte
and Vue, and using Compose was quite a daunting process for me, especially since while most of the concepts are the same,
it just felt very unintuitive to me.

Therefore, this library, which painstakingly took 2 years to make because of college, came to fruition. 

The requirements were:

* Make it dead simple to the point where a JavaScript developer could pick up the main general concepts of the framework
* Make it near comparable to Compose in terms of performance
* Leverage newer software in order to make it as seamless as possible to transition over.