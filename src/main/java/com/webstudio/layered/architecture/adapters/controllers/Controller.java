package com.webstudio.layered.architecture.adapters.controllers;

import com.webstudio.layered.architecture.application.UseCaseInteractor;

public abstract class Controller<UseCaseInteractorInput, UseCaseInteractorOutput, ControllerRequest, ControllerResponse> {

	/**
	 * The interactor that executes the use case. Subclasses provide the concrete
	 * implementation via constructor injection.
	 */
	private final UseCaseInteractor<UseCaseInteractorInput, UseCaseInteractorOutput> useCaseInteractor;

	protected Controller(UseCaseInteractor<UseCaseInteractorInput, UseCaseInteractorOutput> useCaseInteractor) {
		this.useCaseInteractor = useCaseInteractor;
	}

	/**
	 * Template method controllers can call from their HTTP handler. It handles
	 * mapping, invocation and exception translation.
	 *
	 * @param controllerRequest
	 *            incoming controller request DTO
	 * @return outgoing controller response DTO
	 */
	protected ControllerResponse handle(ControllerRequest controllerRequest) {
		UseCaseInteractorInput input = toInput(controllerRequest);
		UseCaseInteractorOutput output = useCaseInteractor.execute(input);
		return toResponse(output);
	}

	/**
	 * Convert controller request DTO into the use case input type.
	 */
	protected abstract UseCaseInteractorInput toInput(ControllerRequest controllerRequest);

	/**
	 * Convert use case output into the controller response DTO.
	 */
	protected abstract ControllerResponse toResponse(UseCaseInteractorOutput output);
}
