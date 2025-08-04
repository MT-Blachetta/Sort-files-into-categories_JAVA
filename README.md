# Sort-files-into-categories_JAVA

Desktop tool for organizing files based on their names. The program reads a
list of search terms, scans a source directory and moves all matching files to
an output directory. A simple Swing-based GUI guides the user through the
process.

## Features
* Load search terms from a text file
* Recursively scan a source folder
* Move matched files to a target directory
* Create a report describing all moved files

## Requirements
* Java Development Kit (JDK) 8 or later

## How to Run
1. Compile the sources:
   ```bash
   javac -d bin $(find src -name "*.java")
   ```
2. Start the application:
   ```bash
   java -cp bin GUI.Start
   ```

## Usage
1. Click **Suchbegriffsliste wählen** and select a text file containing the
   keywords to search for.
2. Choose the directory to scan with **Suchverzeichnis wählen**.
3. Select the destination directory with **Kategorie aussuchen**.
4. Press **START** to move matching files. A report file will be created in the
   destination folder.

The application is intended for users who want to quickly sort large numbers of
files into categories based on fragments in their filenames.
