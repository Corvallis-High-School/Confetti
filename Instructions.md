# Instructions

## Make a Fork of this repository

1. Append your GitHub username to the new Repository name
   - If your username is StudentCHS, the new repository will be processing-starter-web-StudentCHS
2. Make sure to select Corvallis-High-School as the owner of this repository
   - You should have received an invitation to join Corvallis-High-School
   - This way you do not need to add me as a collaborator
   - You will also be able to take advantage of more Codespaces allocations

## Confetti in Times Square

### Explore

Run the program. Then click the canvas a few times.

- What does Confetti keep track of right now?
- Confetti has two constructors. How are they different? Which one does Sketch.java use?
- Which line in Sketch.java creates the object? Which line reads its size? Which line changes its size?

### Build the Confetti class

A piece of confetti needs to know more than its size. In Confetti.java:

1. Add instance variables for the piece's other characteristics. Start with x, y, and speed. Keep them private.
2. Set them in the no-parameter constructor, next to the random size. Use Math.random() for a random starting x and a starting y just above the screen.
3. Add a getter for each new variable so Sketch.java can read it.
4. Add a fall() method that moves the piece down by its speed. When it falls off the bottom, send it back to the top at a new random x.
5. In Sketch.java, update drawConfetti() to use getX() and getY(), and call piece.fall() in draw().

Run it. Your piece should fall and loop.

### Make it rain

One piece is not a party. Create at least 100 pieces of confetti and draw them all.
Make it fun by adding these characteristics to make your confetti look realistic:

- Color: festive reds, golds, pinks, whites, silvers
- Depth: bigger pieces (closer to you) fall faster
- Drift: a little side-to-side movement as it falls
- Burst: new confetti appears where you click
- Instead of restarting the confetti when it reaches the bottom:
  - have them accumulate until the last one reaches the bottom
  - then ask the user if they want to restart
  - If they do,
    - delete all the pieces
    - and start again
  - End the program if they do not want to restart

### Add fireworks

Now you will add fireworks to the program. Fireworks will be created as a ring of sparks that expands outward from a point. The fireworks will be created when the user clicks the mouse. The burst will have a limited lifetime, and will disappear after a few seconds. The fireworks will be created in the Firework class, which will be similar to the Confetti class.

#### Build a Firework class

1. Create a new class called Firework.java. It should have the same instance variables as Confetti, plus an age variable to keep track of how long it has been alive.
2. Add a constructor that sets the x and y to the mouse click location, and sets the speed to a random value. Set the age to 0. 
3. Add an update() method which increment the age until it reaches a maximum age, at which point the firework will disappear. 
4. Add methods to Firework which MySketch.java can call to get the x, y, size, color, and age of the firework.
5. Add methods to Firework which MySketch.java can call to update the firework size (ring of sparks) and fade it out as it ages. You can use the age variable to determine how much to fade the firework.

#### Update MySketch.java

1. In MySketch.java, create an ArrayList of Firework objects. When the user clicks the mouse, create a new Firework object and add it to the list.
2. In the draw() method, loop through the list of Firework objects and call their update() method. If a firework has reached its maximum age, remove it from the list. Otherwise, draw it on the screen.
3. In the drawFirework() method, use the firework's age to determine its size and opacity.
4. Run the program. You should see fireworks appear when you click the mouse, and they should fade out after a few seconds.
5. Bonus - Make it fun:
   - Add other visual effects when the fireworks explode.
