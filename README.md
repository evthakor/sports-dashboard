# sports-dashboard
This is a Java command line sports dashboard intended to display upcoming games for your favorite teams.


## Project Goal
I am a huge sports fan, and it can become difficult to manage all my favorite teams with them having different schedules and scores. This dashboard will bring your favorite teams' schedule and scores into one place. 

## MVP
-Ask user for the sports teams the want to display 
-Use API to retrieve sports team info
-Display games/scores in dashboard

## Future Plans
-Use multiple sports and leagues
-Save teams selected by user between sessions
-Display standings 

## Design Documents
Eisenhower Matrix: https://docs.google.com/document/d/13xm2i-PS27EHIO90cs2CM4JPIw9XDetmZ2wZ-aKV8Ls/edit?usp=sharing
System Diagram: https://app.diagrams.net/#G1j2wekB8lyl_yJB2IokWvDyRWOGbj7Yb-#%7B%22pageId%22%3A%22Yz8BkT-RuWfB7M4wfAhb%22%7D

## Tech Stacks
-Lanuage: JAVA
-Interface: Command Line Menu
-API Requests: JAVA's HTTP-client
-JSON Parsing: GSON
-Data Source: TheSportsDB API
-Tools: IntellijIdea , GIT, curl

## Build Milestones
1) Set up the Project
2) Create a sports teams menu where user can select
3) Connect to Sports API
4) Read Responses 
5) Display Dashboard
6) Look for errors and how to handle from the user
7) Final Test for the program


## Setup and Run

To run this dashboard, you will need JDK 11 or newer, GIT, and curl

1) First, clone the repo and open it:
   ```bash
   git clone https://github.com/evthakor/sports-dashboard.git
   cd sports-dashboard
   ```
2) Next Download GSON:
   ```bash
   curl -fL https://repo.maven.apache.org/maven2/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar -o gson.jar
   ```

3) Finally, you can run the dashboard with this line of code:
   ```bash
   java -cp gson.jar src/Main.java
   ```

## Example Run
The following is an example when the Dashboard is running. The output will depend on the SportsDB API when you run the dashboard.


```text
Purdue Sports Dashboard
1. Purdue Men's Basketball
2. Purdue Football
3. Save a favorite team
4. Look up favorite team's game
0. Exit
Choose an option: 1
Opponent: Iowa
Local date: 2026-12-01
Local time: TBD
Venue: Mackey Arena
```


## Demo

[Purdue Sports Dashboard Walkthrough](https://www.youtube.com/watch?v=RvzfciF018o)



