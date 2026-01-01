package ma.ocp.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import ma.ocp.dao.EmployeDAO;
import ma.ocp.model.Employe;

import java.time.LocalDate;
import java.util.List;

public class InterfaceController {

    @FXML private TextField txtNom;
    @FXML private TextField txtAge;
    @FXML private DatePicker dpDateEntree;
    @FXML private ComboBox<String> cbType;
    @FXML private TextField txtValeur;
    @FXML private CheckBox chkRisque;

    @FXML private TableView<Employe> table;
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colNom;
    @FXML private TableColumn<Employe, Integer> colAge;
    @FXML private TableColumn<Employe, LocalDate> colDate;
    @FXML private TableColumn<Employe, Double> colSalaire;

    @FXML private Label lblSalaireMoyen;

    private final EmployeDAO dao = new EmployeDAO();
    private final ObservableList<Employe> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbType.setItems(FXCollections.observableArrayList("Vendeur", "Producteur"));
        cbType.getSelectionModel().selectFirst();

        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("age"));
        colDate.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dateEntree"));
        colSalaire.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("salaire"));

        table.setItems(data);

        // Quand on clique une ligne -> remplir le formulaire
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldV, sel) -> {
            if (sel != null) {
                txtNom.setText(sel.getNom());
                txtAge.setText(String.valueOf(sel.getAge()));
                dpDateEntree.setValue(sel.getDateEntree());
                cbType.getSelectionModel().select(sel.getTypeEmploye());
                txtValeur.setText(String.valueOf(sel.getValeur()));
                chkRisque.setSelected(sel.isARisque());
            }
        });

        // charger au démarrage
        onAfficher(null);
    }

    private void showAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }




    private void showError(String title, Exception ex) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(ex.getClass().getSimpleName());
        a.setContentText(ex.getMessage());
        a.showAndWait();
    }

    private Employe buildFromForm(Integer id) {
        String nom = txtNom.getText().trim();
        if (nom.isEmpty()) throw new IllegalArgumentException("Nom obligatoire.");

        int age;
        try {
            age = Integer.parseInt(txtAge.getText().trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("Âge invalide.");
        }

        LocalDate dateEntree = dpDateEntree.getValue();
        if (dateEntree == null) throw new IllegalArgumentException("Date d'entrée obligatoire.");

        String type = cbType.getValue();

        double valeur;
        try {
            valeur = Double.parseDouble(txtValeur.getText().trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("Valeur invalide.");
        }

        boolean risque = chkRisque.isSelected();

        // Règle de calcul simple (tu peux adapter selon le TP)
        double salaire;
        if ("Vendeur".equalsIgnoreCase(type)) {
            salaire = valeur * 0.5;     // exemple
        } else {
            salaire = valeur * 5.0;     // exemple
        }
        if (risque) salaire += 200;

        return new Employe(id, nom, age, dateEntree, type, valeur, salaire, risque);
    }

    private void clearForm() {
        txtNom.clear();
        txtAge.clear();
        dpDateEntree.setValue(null);
        cbType.getSelectionModel().selectFirst();
        txtValeur.clear();
        chkRisque.setSelected(false);
        table.getSelectionModel().clearSelection();
    }

    @FXML
    public void onAjouter(ActionEvent e) {
        try {
            Employe emp = buildFromForm(null);
            dao.add(emp);
            onAfficher(null);
            clearForm();
            showAlert("OK", "Employé ajouté.");
        } catch (Exception ex) {
            showError("Erreur Ajouter", ex);
        }
    }

    @FXML
    public void onModifier(ActionEvent e) {
        try {
            Employe selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) throw new IllegalArgumentException("Sélectionne un employé dans la table.");

            Employe emp = buildFromForm(selected.getId());
            dao.update(emp);
            onAfficher(null);
            showAlert("OK", "Employé modifié.");
        } catch (Exception ex) {
            showError("Erreur Modifier", ex);
        }
    }

    @FXML
    public void onSupprimer(ActionEvent e) {
        try {
            Employe selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) throw new IllegalArgumentException("Sélectionne un employé dans la table.");

            dao.delete(selected.getId());
            onAfficher(null);
            clearForm();
            showAlert("OK", "Employé supprimé.");
        } catch (Exception ex) {
            showError("Erreur Supprimer", ex);
        }
    }

    @FXML
    public void onAfficher(ActionEvent e) {
        try {
            List<Employe> list = dao.getAll();
            data.setAll(list);
            onSalaireMoyen(null);
        } catch (Exception ex) {
            showError("Erreur Afficher", ex);
        }
    }

    @FXML
    public void onSalaireMoyen(ActionEvent e) {
        try {
            double avg = dao.getAverageSalary();
            lblSalaireMoyen.setText(String.format("Salaire moyen : %.2f Dhs", avg));
        } catch (Exception ex) {
            showError("Erreur Salaire moyen", ex);
        }
    }
}
