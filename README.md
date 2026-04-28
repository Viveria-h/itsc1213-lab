# Problem Solve F

Hello ITSC 1213!
For today's lab, you are going to be learning about Git and Javadoc.
Most of the instructions will be on Canvas, but some will be in this here README file.

Before the start of this lab, please be sure you've installed [git](https://git-scm.com/install/).

> [!IMPORTANT]
> While this README includes a lot of information, Canvas will include numbered tasks with further instructions on what you must do.

## Task A - Clone the repository

In your ITSC 1213 labs directory, clone this repository with the following command in the terminal:
```bash
git clone https://github.com/Magnetize8953/problemsolvef.git
```

With this repository cloned, you should be able to change into its directory with the following command:
```bash
cd problemsolvef
```

## Task B - Explore the repository

Look through the files and answer the following questions:
1. What files are included in the repository?
    AQueue, Main, Node, and a .gitignore
2. When was the first commit committed?
    Mon Apr 20 10:16:12 2026
3. What is the hash of the second commit?
    52d68fde031b1ed577591c382bdd8827e5a2d650
4. What is the message of the most recent commit?
    add readme
5. Information on Alan Turing.
    Alan Turing was a British mathematician and computer scientist who is widley considered on of the fathers of modern computing.


## Task C - Implement the linked list

As you should have found, there is an abstract class, `AQueue`, in this repository.
For this lab, you are tasked with implementing a linked list queue.
This will involve creating a class called `LinkedListQueue` which extends the aforementioned `AQueue` class.

> [!TIP]
> Take a look at the Javadoc in the `AQueue` class.

## Task D - Use your queue

This repository includes a `Main` class and method.
You can use this to test your queue.
It should run perfectly.

Once it starts to run perfectly, try your own versions.
Perhaps make a Person class and create a LinkedListQueue with Persons.
