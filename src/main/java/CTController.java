import javax.swing.*;

public class CTController extends JFrame {
    private CTModel model;
    private CTView view;

    public CTController(CTModel model) {
        this.model = model;
        view = new CTView(model.getAllMakes());
        view.setMakeDropdownAction(e -> updateModelDropdown());
        view.setModelDropdownAction(e -> updateModelYear());
        view.setCalcAction(e -> calcCarbonEmission());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocation(100, 100);
        setSize(800, 400);

        add(view);

        setVisible(true);
    }
    private void updateModelDropdown() {
        String selectedMake = view.getSelectedMake();
        if (selectedMake != null) {
            model.setMake(selectedMake);
            view.updateModelDropdown(model.getModelsFromMake());
        }
    }
    private void updateModelYear() {
        String selectedModel = view.getSelectedModel();
        if (selectedModel != null) {
            model.setModel(selectedModel);
            view.updateModelYear(model.getYearsFromModel());
        }
    }
    private void calcCarbonEmission(){
        Integer distance = view.getDistance();
        String carYear = view.getSelectedYear();
        if(carYear != null && distance >= 0)
        {
            model.setCarYear(carYear);
            model.setDistance(distance);
            view.updateEmission (model.getCarCarbonEmission());
            model.registerEmission();

        }
        else {
            throw new IllegalArgumentException("The inputted distance is not valid");
        }

    }
}
