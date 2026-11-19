package main.java.primitives.go;

import org.nlogo.api.Argument;
import org.nlogo.api.Command;
import org.nlogo.api.Context;
import org.nlogo.api.ExtensionException;
import org.nlogo.core.Syntax;
import org.nlogo.core.SyntaxJ;

import main.java.burlap.QLearningAlgorithm;
import main.java.model.AgentLearning;
import main.java.model.Session;

public class ActCommand implements Command {

    @Override
    public Syntax getSyntax() {
        return SyntaxJ.commandSyntax();
    }

    @Override
    public void perform(Argument[] args, Context context) throws ExtensionException {
        AgentLearning agent = Session.getInstance().getAgent(context.getAgent());
        if (agent == null) {
            throw new ExtensionException(
                "qlearningextension:act was called by an agent with no learning setup. "
                + "Define state-def, actions, etc. for this agent first.");
        }

        if (!"qlearning".equals(agent.algorithm)) {
            throw new ExtensionException(
                "qlearningextension:act only supports the qlearning algorithm, but this agent uses \""
                + agent.algorithm + "\".");
        }

        QLearningAlgorithm learning = QLearningAlgorithm.getInstance(args, context);
        learning.act(context);
    }
}