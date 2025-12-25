package ma.xproce.examen.service;

import ma.xproce.examen.dao.entities.Action;
import ma.xproce.examen.dao.entities.Don;

import java.util.List;

public interface IActionService {
    Action saveAction(Action action);

    List<Don> getDonsByActionId(Long actionId);

    List<Action> getActions();
}
