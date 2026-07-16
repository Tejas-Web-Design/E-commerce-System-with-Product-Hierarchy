/**
 * 
 */
package com.ecommerce.utils;

/**
 * 
 */


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    // Save Data Into File

	// Save Data Into File

	public static <T> void saveData(String filePath,
	                                List<T> data) {

	    try {

	        File file = new File(filePath);

	        File parent = file.getParentFile();

	        if (parent != null && !parent.exists()) {

	            parent.mkdirs();

	        }

	        ObjectOutputStream output =
	                new ObjectOutputStream(
	                        new FileOutputStream(file));

	        output.writeObject(new ArrayList<>(data));

	        output.close();

	        System.out.println("✅ Data saved successfully.");

	    }

	    catch (Exception e) {

	        System.out.println("❌ Error Saving Data : "
	                + e.getMessage());

	    }

	}

    // Load Data From File

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> loadData(String filePath) {

        try {

            File file = new File(filePath);

            if (!file.exists()) {

                return new ArrayList<>();

            }

            ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(file));

            ArrayList<T> data =
                    (ArrayList<T>) input.readObject();

            input.close();

            return data;

        }

        catch (Exception e) {

            System.out.println("❌ Error Loading Data : "
                    + e.getMessage());

            return new ArrayList<>();

        }

    }

}
