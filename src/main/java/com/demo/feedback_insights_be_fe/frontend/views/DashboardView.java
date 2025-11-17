package com.demo.feedback_insights_be_fe.frontend.views;

import com.demo.feedback_insights_be_fe.data.entity.Insight;
import com.demo.feedback_insights_be_fe.data.repository.InsightRepository;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Feedback Dashboard")
public class DashboardView extends VerticalLayout {

    public DashboardView(InsightRepository insightRepository) {
        add(new H1("Feedback Insights Dashboard"));

        Grid<Insight> grid = new Grid<>(Insight.class);
        grid.setItems(insightRepository.findAll());
        grid.setColumns("sentiment", "topics", "actionableInsight");

        add(grid);
    }
}
