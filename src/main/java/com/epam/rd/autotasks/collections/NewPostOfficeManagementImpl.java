package com.epam.rd.autotasks.collections;

import java.math.BigDecimal;
import java.util.*;

public class NewPostOfficeManagementImpl implements NewPostOfficeManagement {
    private List<Box> parcels;

    /**
     * Creates own storage and appends all parcels into it.
     * It must add either all the parcels or nothing, if an exception occurs.
     *
     * @param boxes a collection of parcels.
     * @throws NullPointerException if the parameter is {@code null}
     *                              or contains {@code null} values.
     */
    public NewPostOfficeManagementImpl(Collection<Box> boxes) {
        // place your code here

        if (boxes == null) {
            throw new NullPointerException();
        }

        for (Box box : boxes) {
            if (box == null) {
                throw new NullPointerException();
            }
        }

        this.parcels = new ArrayList<>(boxes);

    }

    @Override
    public Optional<Box> getBoxById(int id) {
        // place your code here

        Collections.sort(parcels, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return Integer.compare(b1.getId(), b2.getId());
            }
        });

        // Use binarySearch with null key and custom comparator
        int index = Collections.binarySearch(parcels, null, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                // Compare b1's ID to the target ID
                return Integer.compare(b1.getId(), id);
            }
        });

        if (index >= 0) {
            return Optional.of(parcels.get(index));
        } else {
            return Optional.empty();
        }

    }

    @Override
    public String getDescSortedBoxesByWeight() {
        // place your code here
       
for (Box box : parcels) {
        if (box == null) {
            throw new NullPointerException();
        }
    }

    Collections.sort(parcels, new Comparator<Box>() {
        @Override
        public int compare(Box box1, Box box2) {
            return Double.compare(box2.getWeight(), box1.getWeight()); // Descending
        }
    });

    StringBuilder result = new StringBuilder();
    for (Box parcel : parcels) {
        result.append(parcel.toString()).append("\n");
    }

    return result.toString();


    }

    @Override
    public String getAscSortedBoxesByCost() {
        // place your code here

        for (Box box : parcels) {
            if (box == null) {
                throw new NullPointerException();
            }
        }

        // Sort parcels by cost in ascending order
        Collections.sort(parcels, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return b1.getCost().compareTo(b2.getCost());
            }
        });

        // Build the result string
        StringBuilder result = new StringBuilder();
        for (Box box : parcels) {
            result.append(box.toString()).append("\n");
        }

        return result.toString();

    }

    @Override
    public List<Box> getBoxesByRecipient(String recipient) {
        // place your code here

        if (recipient == null) {
            throw new NullPointerException();
        }

        // Sort parcels by recipient name
        Collections.sort(parcels, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return b1.getRecipient().compareTo(b2.getRecipient());
            }
        });

        // Find one matching box using binarySearch
        int index = Collections.binarySearch(parcels, null, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                // Since we can't create a new Box, we simulate comparison with the recipient
                return b1.getRecipient().compareTo(recipient);
            }
        });

        // If not found, return empty list
        if (index < 0) {
            return new ArrayList<>();
        }

        // Collect all boxes with the same recipient using for-each
        List<Box> result = new ArrayList<>();
        for (Box box : parcels) {
            if (box.getRecipient().equals(recipient)) {
                result.add(box);
            }
        }

        return result;

    }
}
