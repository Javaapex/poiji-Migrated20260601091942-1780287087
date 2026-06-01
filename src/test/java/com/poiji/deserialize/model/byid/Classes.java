package com.poiji.deserialize.model.byid;

import com.poiji.annotation.ExcelCellRange;

public class Classes {

	@ExcelCellRange
	private PersonATest classA;
	@ExcelCellRange
	private PersonBTest classB;

	public PersonATest getClassA() {
		return classA;
	}

	public void setClassA(PersonATest classA) {
        Objects.requireNonNull(classA, "classA cannot be null");
		this.classA = classA;
	}

	public PersonBTest getClassB() {
		return classB;
	}

	public void setClassB(PersonBTest classB) {
        Objects.requireNonNull(classB, "classB cannot be null");
		this.classB = classB;
	}

}
