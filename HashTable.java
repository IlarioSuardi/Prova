class HashTable {
    private Nodo[] array;

    public HashTable(int size) {
        array = new Nodo[size];
    }

    public void add(String key, String value) {
        int i = key.hashCode() % array.length;

        if (i < 0) {
            i = -i;
        }

        if (array[i] == null) {
            array[i] = new Nodo(key, value);
        } else {
            Nodo corrente = array[i];

            while (corrente.next != null) {
                if (corrente.key.equals(key)) {
                    corrente.value = value;
                    return;
                }
                corrente = corrente.next;
            }

            if (corrente.key.equals(key)) {
                corrente.value = value;
            } else {
                corrente.next = new Nodo(key, value);
            }
        }
    }

    public String get(String key) {
        int i = key.hashCode() % array.length;

        if (i < 0) {
            i = -i;
        }

        Nodo corrente = array[i];

        while (corrente != null) {
            if (corrente.key.equals(key)) {
                return corrente.value;
            }
            corrente = corrente.next;
        }

        return null;
    }

    public void stampa() {
        for (int i = 0; i < array.length; i++) {
            Nodo corrente = array[i];
            System.out.print(i + ": ");

            while (corrente != null) {
                System.out.print("(" + corrente.key + "," + corrente.value + ") -> ");
                corrente = corrente.next;
            }

            System.out.println("null");
        }
    }
}