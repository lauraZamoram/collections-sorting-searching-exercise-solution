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
        if (boxes == null) {
            throw new NullPointerException();
        }

        for (Box b : boxes) {
            if (b == null) {
                throw new NullPointerException();
            }
        }

        this.parcels = new ArrayList<>(boxes);
    }

    @Override
    public Optional<Box> getBoxById(int id) {
        // sort by id before binary search
        Collections.sort(parcels, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return Integer.compare(b1.getId(), b2.getId());
            }
        });

        // create dummy Box for searching
        Box key = new Box("dummy", "dummy", 0, 0, BigDecimal.ZERO, "dummy", 0) {
            @Override
            public int getId() {
                return id;
            }
        };

        int index = Collections.binarySearch(parcels, key, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return Integer.compare(b1.getId(), b2.getId());
            }
        });

        if (index >= 0) {
            return Optional.of(parcels.get(index));
        }
        return Optional.empty();
    }

    @Override
public String getDescSortedBoxesByWeight() {
    List<Box> sorted = new ArrayList<>(parcels);
    Collections.sort(sorted, new Comparator<Box>() {
        @Override
        public int compare(Box o1, Box o2) {
            int res = Double.compare(o2.getWeight(), o1.getWeight());
            if (res == 0) {
                return Integer.compare(o1.getId(), o2.getId());
            }
            return res;
        }
    });

    StringBuilder sb = new StringBuilder();
    boolean first = true;
    for (Box b : sorted) {
        if (!first) {
            sb.append("\n");
        } else {
            first = false;
        }
        sb.append(b);
    }
    return sb.toString();
}

  @Override
public String getAscSortedBoxesByCost() {
    List<Box> sorted = new ArrayList<>(parcels);
    Collections.sort(sorted, new Comparator<Box>() {
        @Override
        public int compare(Box o1, Box o2) {
            int res = o1.getCost().compareTo(o2.getCost());
            if (res == 0) {
                return Integer.compare(o1.getId(), o2.getId());
            }
            return res;
        }
    });

    StringBuilder sb = new StringBuilder();
    boolean first = true;
    for (Box b : sorted) {
        if (!first) {
            sb.append("\n");
        } else {
            first = false;
        }
        sb.append(b);
    }
    return sb.toString();
}


    @Override
    public List<Box> getBoxesByRecipient(String recipient) {
        if (recipient == null) {
            throw new NullPointerException();
        }

        // sort by recipient before binary search
        Collections.sort(parcels, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return b1.getRecipient().compareTo(b2.getRecipient());
            }
        });

        // dummy key for search
        Box key = new Box("dummy", recipient, 0, 0, BigDecimal.ZERO, "dummy", 0);

        int index = Collections.binarySearch(parcels, key, new Comparator<Box>() {
            @Override
            public int compare(Box b1, Box b2) {
                return b1.getRecipient().compareTo(b2.getRecipient());
            }
        });

        if (index < 0) {
            return new ArrayList<>();
        }

        // collect all parcels with the same recipient
        List<Box> result = new ArrayList<>();

        // expand left
        int left = index;
        while (left >= 0 && parcels.get(left).getRecipient().equals(recipient)) {
            left--;
        }

        // expand right
        int right = index;
        while (right < parcels.size() && parcels.get(right).getRecipient().equals(recipient)) {
            right++;
        }

        for (int i = left + 1; i < right; i++) {
            result.add(parcels.get(i));
        }

        return result;
    }
}
