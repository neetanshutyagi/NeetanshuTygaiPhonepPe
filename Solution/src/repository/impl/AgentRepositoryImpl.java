package repository.impl;

import model.Agent;
import repository.AgentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgentRepositoryImpl implements AgentRepository {

    private final Map<String, Agent> agents;

    public AgentRepositoryImpl(){
        this.agents = new HashMap<>();
    }

    @Override
    public void addAgent(Agent agent) {
        agents.put(agent.getEmail(), agent);
        System.out.println("Agent: " + agent.getName() + "Created");
    }

    @Override
    public List<Agent> getAllAgents() {
        return new ArrayList<>(agents.values());
    }
}
