package sectiona;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

public class Series implements SeriesActions {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    //  method to capture a new series
    @Override
    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("*************************************************");

        System.out.print("Enter the series id: ");
        String id = input.nextLine();

        System.out.print("Enter the series name: ");
        String name = input.nextLine();

        //  Validating the  age restriction
        int ageRestriction = 0;
        while (true) {
            System.out.print("Enter age restriction: ");
            String ageInput = input.nextLine();

            try {
                ageRestriction = Integer.parseInt(ageInput);
                if (ageRestriction >= 2 && ageRestriction <= 18) {
                    break;
                } else {
                    System.out.println("You have entered a incorrect series age!!!");
                    System.out.println("Pleases re-enter the series age>>");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.println("Pleases re-enter the series age>>");
            }
        }

        System.out.print("Enter the number of episodes for "+name+": ");
        String episodes = input.nextLine();

        seriesList.add(new SeriesModel(id, name,String.valueOf(ageRestriction) , episodes));

        System.out.println("sectiona.Series processed successfully!!!");
    }


    // method to search series  by id
    @Override
    public void SearchSeries(String searchId) {
        for (SeriesModel s : seriesList) {
            if (s != null && searchId.equalsIgnoreCase(s.SeriesId)) {
                System.out.println("------------------------------------------");
                System.out.println(s);
                System.out.println("-------------------------------------------");
                return;
            }
        }
        System.out.println("-----------------------------------------------------");
        System.out.println("sectiona.Series with sectiona.Series Id: " + searchId + " was not found!");
        System.out.println("-----------------------------------------------------");
    }

    // method to update series
    @Override
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getId().equalsIgnoreCase(id)) {

                System.out.print("Enter the new series name: ");
                String name = input.nextLine();
                if (!name.isEmpty()) s.SeriesName = name;

                System.out.print("Enter the  age restriction: ");
                String ageInput = input.nextLine();
                if (!ageInput.isEmpty()) s.SeriesAge = ageInput;

                System.out.print("Enter the new series number of episodes: ");
                String episodesInput = input.nextLine();
                if (!episodesInput.isEmpty()) {
                    try {
                        int ep = Integer.parseInt(episodesInput);
                        if (ep > 0) {
                            s.SeriesNumberOfEpisodes = episodesInput;
                        } else {
                            System.out.println("Invalid number of episodes. Keeping current ");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number. Keeping current.");
                    }
                }

                System.out.println("sectiona.Series updated successfully!");
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // method to Delete  a series
    @Override
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println("Are you sure you want to delete series " + s.SeriesId + " from the system? Yes(y) to delete. ");
                String confirm = input.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("----------------------------------------------");
                    System.out.println("sectiona.Series with sectiona.Series Id: "+s.SeriesId+" WAS deleted !");
                    System.out.println("----------------------------------------------");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // method to Print report
    @Override
    public void SeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        System.out.println("*************************************************");

        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            int count = 1;
            for (SeriesModel s : seriesList) {
                System.out.println("sectiona.Series " + count);
                System.out.println("--------------------------------------------");
                System.out.println(s);
                System.out.println("---------------------------------------------");
                count++;
            }
        }
    }

    //method to exit application
    public void ExitSeriesApplication() {
        System.out.println("Goodbye! Application will now close.");
        System.exit(0);
    }

    // Menu method
    public void showMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update a series age restriction.");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025.");
        System.out.println("(6) Exit application.");
        System.out.print("Enter choice: ");

        String choice = input.nextLine();

        switch (choice) {
            case "1":
                CaptureSeries();
                break;
            case "2":
                System.out.print("Enter the  series id to search: ");
                String searchId = input.nextLine();
                SearchSeries(searchId);
                break;
            case "3":
                UpdateSeries();
                break;
            case "4":
                DeleteSeries();
                break;
            case "5":
                SeriesReport();
                break;
            case "6":
                ExitSeriesApplication();
                break;
            default:
                System.out.println("Invalid choice. Try again.");
        }
    }


    //helper methods for unit testing

    //  add Series directly
    public void addSeries(SeriesModel s) {
        seriesList.add(s);
    }

    // find series (returns Series or null)
    public SeriesModel findSeriesById(String id) {
        if (id == null) return null;
        for (SeriesModel s : seriesList) {
            if (s != null && id.equalsIgnoreCase(s.SeriesId)) {
                return s;
            }
        }
        return null;
    }

    //  delete by id (returns true if deleted)
    public boolean deleteSeriesById(String id) {
        Iterator<SeriesModel> it = seriesList.iterator();
        while (it.hasNext()) {
            SeriesModel s = it.next();
            if (s != null && id.equalsIgnoreCase(s.SeriesId)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // update by id
    public boolean updateSeriesById(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel s = findSeriesById(id);
        if (s == null) return false;

        if (newName != null && !newName.isEmpty()) s.SeriesName = newName;

        if (newAge != null && !newAge.isEmpty()) {
            if (!isValidAge(newAge)) return false;
            s.SeriesAge = newAge;
        }

        if (newEpisodes != null && !newEpisodes.isEmpty()) {
            if (!isValidEpisodes(newEpisodes)) return false;
            s.SeriesNumberOfEpisodes = newEpisodes;
        }
        return true;
    }

    //  age validation
    public boolean isValidAge(String ageInput) {
        if (ageInput == null) return false;
        try {
            int age = Integer.parseInt(ageInput);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // episodes validation
    public boolean isValidEpisodes(String episodesInput) {
        if (episodesInput == null) return false;
        try {
            int ep = Integer.parseInt(episodesInput);
            return ep > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }


}

