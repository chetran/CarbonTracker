# Carbon Tracker Application - Agile Software Project Management - DAT257

## Table of Contents

- [Description](#description)
  - [Project scope](#project-scope)
  - [Alignment with UN SDGs](#alignment-with-un-sdgs)
  - [Challenges in the project](#challenges-in-the-project)
- [Visuals](#visuals)
- [Installation](#installation)
  - [PostgreSQL Installation](#postgresql-installation)
  - [Setting Up the Database Locally](#setting-up-the-database-locally)
  - [Configuring the Database Credentials](#configuring-the-database-credentials)
  - [Running the Program](#running-the-program)
- [Roadmap](#roadmap)
- [Authors and acknowledgment](#authors-and-acknowledgment)

---

## Description

This repository is dedicated to the development of software that addresses a real-world problem aligned with the United Nations' Sustainability Goals. Our mission is to create innovative solutions that contribute to a more sustainable future, tackling issues such as climate change, clean energy, responsible consumption, and more.

We will employ Agile software management practices throughout this project, ensuring flexibility, collaboration, and continuous delivery of high-quality solutions. Our goal is to iterate quickly, respond to changing needs, and create software that effectively addresses sustainability challenges in the real world.

### Project scope

Our project aims to develop a waste tracking app that specifically monitors and tracks a user’s carbon dioxide emissions, raising awareness of their environmental impact. The primary objective is to contribute toward addressing the UN’s Sustainable Development Goals (SDGs), with a particular focus on Goal 13 (Climate Action) and Goal 12 (Responsible Consumption and Production).

We will implement an Agile development process using SCRUM methodologies, as outlined in our lectures. Our team will be divided into specialized subgroups to ensure efficient development. One subgroup will focus on designing the user interface (UI), while another will handle the core program logic. The app will utilize APIs to estimate carbon dioxide emissions, with the potential to expand and include additional features over time.

Below is a mock-up of the app design:
![App Mockup](assets/images/FirstMockup.png)

#### Alignment with UN SDGs

**Goal 3: Good Health and Well-being**

Carbon dioxide levels contribute significantly to air pollution, which is associated with health problems such as respiratory issues, heart diseases. By using our app, we can enhance public health and well-being by bringing awareness to some parts of the user's carbon footprint in hopes of the user lowering it.

**Goal 6: Clean Water and Sanitation**

While our app focuses on tracking carbon dioxide emissions, reducing CO2 can have indirect benefits for water quality. Many energy-intensive industries, including manufacturing and transportation, contribute to both CO2 emissions and water pollution through industrial waste. By encouraging users to make more sustainable choices and reduce their carbon footprints, our app promotes a shift away from energy-intensive activities. This can, in turn, lower the demand for industrial processes that contribute to water pollution. Additionally, reducing reliance on fossil fuels, like oil, decreases the risks associated with oil extraction, refining, and transportation, which are major sources of water contamination through spills and toxic byproducts. By helping users make more sustainable lifestyle choices, our app contributes to cleaner water resources and a healthier environment.

**Goal 12: Responsible Consumption and Production**

The app encourages users to make informed choices regarding energy use and transportation by tracking their carbon footprint. By providing data on CO2 emissions from transportation modes, the app helps users adopt more sustainable habits. This directly aligns with Goal 12, as it promotes reducing resource-intensive activities and minimizes waste. Educating users on their environmental impact fosters long-term

**Goal 13: Climate Action**

The main purpose of our app is to track and reduce carbon dioxide emissions, which supports Goal 13. This goal stands for urgent action towards reducing global warming and climate change. The app educates users about their carbon footprint and offers steps for reducing it. In the long term, this leads to behavior changes that help limit carbon emissions and less climate change's effects globally.
Goal 11: Sustainable Cities and Communities
By helping users make more sustainable choices in transportation and energy use the app promotes resource efficiency and reduces waste. In cities and urban areas, reducing individual carbon footprints leads to cleaner air, better quality of life, and healthier, more sustainable communities, aligning with Goal 11.

#### Challenges in the project

As a team, we find two main challenges in our project. First, finding the right APIs and implementing them can be difficult, especially since some team members aren't familiar with how to work with APIs. Second, breaking the project into small tasks for everyone is hard because there are many team members and many members will be engaged in the same tasks.

## Visuals

### Sprint 1
Our product lets users estimate the carbon emissions from their vehicle use. By selecting their car’s make, model, year, and entering the distance they've driven, it calculates how much CO2 they've produced. 

![mvp1](assets/images/mvp1.png)

## Installation

To run the program, you need the following dependencies installed:

- **Java JDK 17**: [Download here](https://www.oracle.com/java/technologies/downloads/)
- **Maven**: [Download here](https://maven.apache.org/download.cgi)
- **PostgreSQL**: Version 13+ is recommended. [Download here](https://www.postgresql.org/download/)

### PostgreSQL Installation

When installing PostgreSQL, you will be prompted to set a password for the `postgres` user. We recommend using the password `postgres`, but you can choose a different one if preferred. Please make a note of this password as it will be required later.

### Setting Up the Database Locally

Since we are not running a server for this project, you'll need to set up the database locally.

1. After installing PostgreSQL on your system, run the SQL script located at `src/main/sql/run.sql` to initialize the database.

   The method to run the script depends on your operating system:

#### Windows:
Open the terminal (or command prompt) and run the command to execute the SQL file with PostgreSQL.
```bash
&"path-to-postgres\bin\psql.exe" -f "path-to-sql-file" postgresql://postgres:<your-password>@127.0.0.1
```

Exampel:
```bash
&"C:\Program Files\PostgreSQL\16\bin\psql.exe" -f "C:\Users\emilia\tda357\lab1\run.sql" postgresql://postgres:postgres@127.0.0.1
```
   
#### macOS:
Run the appropriate command in the terminal to execute the SQL file with PostgreSQL.

```bash
psql -f "path-to-sql-file" postgresql://postgres:<your-password>@127.0.0.1
```

Exampel:
```bash
psql -f "/Users/emilia/tda357/lab1/run.sql" postgresql://postgres:postgres@127.0.0.1
```

#### Linux:
Run the corresponding command in the terminal to execute the SQL file with PostgreSQL.

```bash
psql -d postgres -f "path-to-sql-file"
```

Exampel:
```bash
psql -d postgres -f ~/tda357/run.sql
```

### Configuring the Database Credentials

If you have set a custom username or password during PostgreSQL installation, you will need to update the credentials in the project code:

1. Navigate to `src/main/java/ApiManager/DBWrapper.java`.
2. Edit the file to reflect your PostgreSQL username and password.

### Running the Program

Once the database is set up:

1. Run the main program. The first time you run it, you will see a prompt asking you to wait while all the necessary data is retrieved. This process may take some time, depending on your computer and internet speed, as it will fetch all the necessary car data. You only need to do this once.

2. After the data is retrieved, you will be prompted to re-run the program. Upon restarting, the program should work as expected. Subsequent runs will load much faster since all data has already been retrieved.



## Roadmap

(If you have ideas for releases in the future, it is a good idea to list them in the README.)

## Authors and acknowledgment

(Show your appreciation to those who have contributed to the project.)
