package ma.xproce.examen.service;

import ma.xproce.examen.dao.entities.Action;
import ma.xproce.examen.dao.entities.Don;
import ma.xproce.examen.dao.repositories.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IactionServiceImpl implements IActionService {

    @Autowired
    ActionRepository actionRepository;

    @Override
    public Action saveAction(Action action) {
       return actionRepository.save(action);
    }

    @Override
    public List<Don> getDonsByActionId(Long actionId) {
        Action action = actionRepository.findById(actionId).orElse(null);
        List <Don> donParAction = action.getDons();
        return action.getDons();
    }

    @Override
    public List<Action> getActions() {
        return actionRepository.findAll();
    }
}
