public enum GeoPoliticalZone {
    NORTH_CENTRAL(new String[]{"Benue", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau", "FCT", "Abuja"}, "North Central"),
    NORTH_EAST(new String[]{"Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"}, "North East"),
    NORTH_WEST(new String[]{"Kaduna", "Katsina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara"}, "North West"),
    SOUTH_EAST(new String[]{"Abia", "Anambra", "Ebonyi", "Enugu", "Imo"}, "South East"),
    SOUTH_SOUTH(new String[]{"Akwa Ibom", "Bayelsa", "Cross River", "Delta", "Edo", "Rivers"}, "South South"),
    SOUTH_WEST(new String[]{"Ekiti", "Lagos", "Osun", "Ondo", "Ogun", "Oyo"}, "South West");

    private String[] states;
    private String name;

    GeoPoliticalZone(String[] states, String name) {
        this.states = states;
        this.name = name;
    }

    public boolean contains(String state) {
        boolean found = false;
        for (int index = 0; index < states.length; index++) {
            found = found || states[index].equalsIgnoreCase(state);
        }
        return found;
    }

    public String getResult(String state) {
        String result = "";
        int count = 0;
        while (count < 1 && contains(state)) {
            result = state + " is in " + name;
            count++;
        }
        return result;
    }
}