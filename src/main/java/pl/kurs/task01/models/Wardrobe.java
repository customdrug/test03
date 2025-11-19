package pl.kurs.task01.models;

import java.io.Serializable;
import java.util.*;


public class Wardrobe implements Iterable<Clothing>, Serializable {

    private Storage<Clothing> storage;
    private boolean isStorageInitialized = false;


    public Wardrobe() {
    }

    public int size() {
        return !isStorageInitialized ? 0 : storage.size();
    }

    @SafeVarargs
    public final void addClothing(Clothing... clothing) {
        if (clothing.length == 0)
            return;
        if (!isStorageInitialized) {
            int n = clothing.length;

            if (n == 1) {
                storage = new Storage1<>(clothing[0]);
            } else if (n == 2) {
                storage = new Storage2<>(clothing[0], clothing[1]);
            } else if (n == 3) {
                storage = new Storage3<>(clothing[0], clothing[1], clothing[2]);
            } else if (n == 4) {
                storage = new Storage4<>(clothing[0], clothing[1], clothing[2], clothing[3]);
            } else if (n == 5) {
                storage = new Storage5<>(clothing[0], clothing[1], clothing[2], clothing[3], clothing[4]);
            } else {
                StorageList<Clothing> list = new StorageList<>();
                for (Clothing c : clothing)
                    list.addNode(c);
                storage = list;
            }
            isStorageInitialized = true;
        } else {
            for (Clothing c : clothing)
                storage = storage.add(c);
        }
    }

    public List<Clothing> getClothes() {
        if (!isStorageInitialized)
            return Collections.emptyList();
        List<Clothing> result = new ArrayList<>();
        for (Clothing e : this) {
            result.add(e);
        }
        return result;
    }


    @Override
    public Iterator<Clothing> iterator() {
        if (!isStorageInitialized)
            return Collections.emptyIterator();
        return storage.iterator();
    }


    private interface Storage<T extends Clothing> extends Iterable<T>, Serializable {
        Storage<T> add(T e);

        int size();
    }

    /// stworzyłem klasy wewnetrzne do przechowywania od 1 do 5 elementów.
    /// (podczas dogłębnej analizy dotychczasowych danych udało sie zaobserwować, że
    /// to właśnie od 1 do 5 ubrań ludzie najczęściej wrzucają na raz do pustej, swiezo utworzonej szafy)
    /// (a tak naprawdę zrobiłem to aby zaprezentować rozbudowane podejście do tego zagadnienia,
    /// które warto byłoby zaimplementowac w wypadku częstego dodawania kilku ubrań na raz do pustej szafy(dla poprawy optymalizacji)
    /// jak jest to zrobione naprzykład przy Set.of() tylko ze tutaj można jeszcze dodawać po) w tym wypadku raczej nie było to potrzebne.
    /// jeśli jednak chce się do niej wrzucić kolejne ubrania lub więcej ubrań niż 5 na raz
    /// wtedy korzystamy z node'ów

    private static class Storage1<T extends Clothing> implements Storage<T> {
        private final T e1;

        private Storage1(T e1) {
            this.e1 = e1;
        }

        @Override
        public Storage<T> add(T e) {
            StorageList<T> list = new StorageList<>();
            list.addNode(e1);
            list.addNode(e);
            return list;
        }

        @Override
        public int size() {
            return 1;
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<T>() {
                private int index = 0;

                @Override
                public boolean hasNext() {
                    return index < size();
                }

                @Override
                public T next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    index++;
                    return e1;
                }
            };
        }
    }

    private static class Storage2<T extends Clothing> implements Storage<T> {
        private final T e1, e2;

        public Storage2(T e1, T e2) {
            this.e1 = e1;
            this.e2 = e2;
        }

        @Override
        public Storage<T> add(T e) {
            StorageList<T> list = new StorageList<>();
            list.addNode(e1);
            list.addNode(e2);
            list.addNode(e);
            return list;
        }

        @Override
        public int size() {
            return 2;
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<T>() {
                private int index = 0;

                @Override
                public boolean hasNext() {
                    return index < size();
                }

                @Override
                public T next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    return switch (index++) {
                        case 0 -> e1;
                        case 1 -> e2;
                        default -> throw new NoSuchElementException();
                    };
                }
            };
        }
    }

    private static class Storage3<T extends Clothing> implements Storage<T> {
        private final T e1, e2, e3;

        public Storage3(T e1, T e2, T e3) {
            this.e1 = e1;
            this.e2 = e2;
            this.e3 = e3;
        }

        @Override
        public Storage<T> add(T e) {
            StorageList<T> list = new StorageList<>();
            list.addNode(e1);
            list.addNode(e2);
            list.addNode(e3);
            list.addNode(e);
            return list;
        }

        @Override
        public int size() {
            return 3;
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<T>() {
                private int index = 0;

                @Override
                public boolean hasNext() {
                    return index < size();
                }

                @Override
                public T next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    return switch (index++) {
                        case 0 -> e1;
                        case 1 -> e2;
                        case 2 -> e3;
                        default -> throw new NoSuchElementException();
                    };
                }
            };
        }
    }

    private static class Storage4<T extends Clothing> implements Storage<T> {
        private final T e1, e2, e3, e4;

        public Storage4(T e1, T e2, T e3, T e4) {
            this.e1 = e1;
            this.e2 = e2;
            this.e3 = e3;
            this.e4 = e4;
        }

        @Override
        public Storage<T> add(T e) {
            StorageList<T> list = new StorageList<>();
            list.addNode(e1);
            list.addNode(e2);
            list.addNode(e3);
            list.addNode(e4);
            list.addNode(e);
            return list;
        }


        @Override
        public int size() {
            return 4;
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<T>() {
                private int index = 0;

                @Override
                public boolean hasNext() {
                    return index < size();
                }

                @Override
                public T next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    return switch (index++) {
                        case 0 -> e1;
                        case 1 -> e2;
                        case 2 -> e3;
                        case 3 -> e4;
                        default -> throw new NoSuchElementException();
                    };
                }
            };
        }
    }

    private static class Storage5<T extends Clothing> implements Storage<T> {
        private final T e1, e2, e3, e4, e5;

        public Storage5(T e1, T e2, T e3, T e4, T e5) {
            this.e1 = e1;
            this.e2 = e2;
            this.e3 = e3;
            this.e4 = e4;
            this.e5 = e5;
        }

        @Override
        public Storage<T> add(T e) {
            StorageList<T> list = new StorageList<>();
            list.addNode(e1);
            list.addNode(e2);
            list.addNode(e3);
            list.addNode(e4);
            list.addNode(e5);
            list.addNode(e);
            return list;
        }


        @Override
        public int size() {
            return 5;
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<T>() {
                private int index = 0;

                @Override
                public boolean hasNext() {
                    return index < size();
                }

                @Override
                public T next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    return switch (index++) {
                        case 0 -> e1;
                        case 1 -> e2;
                        case 2 -> e3;
                        case 3 -> e4;
                        case 4 -> e5;
                        default -> throw new NoSuchElementException();
                    };
                }
            };
        }
    }

    ///Node'y
    private static class StorageList<T extends Clothing> implements Storage<T> {

        private Node<T> head;
        private int size;

        private static class Node<T> implements Serializable {
            T value;
            Node<T> next;

            public Node(T value) {
                this.value = value;
            }
        }

        private void addNode(T e) {
            Node<T> n = new Node<>(e);
            n.next = head;
            head = n;
            size++;
        }

        public StorageList() {
        }

        @Override
        public Storage<T> add(T e) {
            addNode(e);
            return this;
        }


        @Override
        public int size() {
            return size;
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<T>() {
                private Node<T> current = head;

                @Override
                public boolean hasNext() {
                    return current != null;
                }

                @Override
                public T next() {
                    if (current == null)
                        throw new NoSuchElementException();
                    T value = current.value;
                    current = current.next;
                    return value;
                }
            };
        }
    }


}
