# 138-Project
How do you play Craps?

To play Craps you roll two dice. To win on the first roll you have to either get 7 or 11, but if you get 2,3, or 12 you lose. When you get any other total is known as the "Point" Now you will roll again till you get the Point again or get a 7.

When does a player win?

A player wins when the come out roll is 7 or 11 but another way they can win is if the Point was set and roll the number again before getting a 7. 

What code components are necessary to build the game?

The code components that are necessary to build the game are a Scanner to get the user's input and Math.random() so you can cast an integer for the dice. Another component that you need is the if/else loop because to sort the come out roll and need logical operators such as ||, &&, !. Lastly, you need to include String.equals() to check if the player wants to play the game again. 

Where does DeMorgan's law apply to the logic?
The DeMorgan Law applies in the loop which keeps rolling for the point. We need to keep rolling until when the roll is not 7 or the Point. This is the same as keep on rolling until it is the Point or a 7. This is what it is saying in code terms: 
(!(currentRoll == point || currentRoll == 7))

Create a truth table based on the game logic.
A      B      !(A||B)      !A&&B      Result
T      F        F            F          Stop: Win
T      T        F            F          Not possible since point will never be 7
F      T        F            F          Stop: Lost
F      F        T            T          Roll Again
