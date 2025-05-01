package com.example.gestionchalet.model;

import javafx.beans.InvalidationListener;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class Chalet {
    private static int id=0;
    private String nom;
    private String description;
    private String adresse;
    private int prix;
    private int capacite;
    private ObservableList<Chalet> listesChalets = new ObservableList<Chalet>() {
        @Override
        public void addListener(ListChangeListener<? super Chalet> listChangeListener) {

        }

        @Override
        public void removeListener(ListChangeListener<? super Chalet> listChangeListener) {

        }

        @Override
        public boolean addAll(Chalet... chalets) {
            return false;
        }

        @Override
        public boolean setAll(Chalet... chalets) {
            return false;
        }

        @Override
        public boolean setAll(Collection<? extends Chalet> collection) {
            return false;
        }

        @Override
        public boolean removeAll(Chalet... chalets) {
            return false;
        }

        @Override
        public boolean retainAll(Chalet... chalets) {
            return false;
        }

        @Override
        public void remove(int i, int i1) {

        }

        @Override
        public int size() {
            return 0;
        }

        @Override
        public boolean isEmpty() {
            return false;
        }

        @Override
        public boolean contains(Object o) {
            return false;
        }

        @NotNull
        @Override
        public Iterator<Chalet> iterator() {
            return null;
        }

        @NotNull
        @Override
        public Object[] toArray() {
            return new Object[0];
        }

        @NotNull
        @Override
        public <T> T[] toArray(@NotNull T[] a) {
            return null;
        }

        @Override
        public boolean add(Chalet chalet) {
            return false;
        }

        @Override
        public boolean remove(Object o) {
            return false;
        }

        @Override
        public boolean containsAll(@NotNull Collection<?> c) {
            return false;
        }

        @Override
        public boolean addAll(@NotNull Collection<? extends Chalet> c) {
            return false;
        }

        @Override
        public boolean addAll(int index, @NotNull Collection<? extends Chalet> c) {
            return false;
        }

        @Override
        public boolean removeAll(@NotNull Collection<?> c) {
            return false;
        }

        @Override
        public boolean retainAll(@NotNull Collection<?> c) {
            return false;
        }

        @Override
        public void clear() {

        }

        @Override
        public Chalet get(int index) {
            return null;
        }

        @Override
        public Chalet set(int index, Chalet element) {
            return null;
        }

        @Override
        public void add(int index, Chalet element) {

        }

        @Override
        public Chalet remove(int index) {
            return null;
        }

        @Override
        public int indexOf(Object o) {
            return 0;
        }

        @Override
        public int lastIndexOf(Object o) {
            return 0;
        }

        @NotNull
        @Override
        public ListIterator<Chalet> listIterator() {
            return null;
        }

        @NotNull
        @Override
        public ListIterator<Chalet> listIterator(int index) {
            return null;
        }

        @NotNull
        @Override
        public List<Chalet> subList(int fromIndex, int toIndex) {
            return List.of();
        }

        @Override
        public void addListener(InvalidationListener invalidationListener) {

        }

        @Override
        public void removeListener(InvalidationListener invalidationListener) {

        }
    };

    public Chalet(String nom, String adresse, int prix, int capacite) {
        id++;
        this.nom = nom;
        this.adresse = adresse;
        this.prix = prix;
        this.capacite = capacite;
    }

    //getters and setters
    public String getNom() {
        return nom;
    }
    public String getDescription() {
        return description;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getCapacite() {
        return capacite;
    }

    public String getAdresse() {
        return adresse;
    }

    @Override
    public String toString() {
        return "Chalet{" +
                "id =" + id +
                ", nom ='" + nom + '\'' +
                ", description du Chalet ='" + description + '\'' +
                ", adresse du chalet ='" + adresse + '\'' +
                '}';
    }


}
