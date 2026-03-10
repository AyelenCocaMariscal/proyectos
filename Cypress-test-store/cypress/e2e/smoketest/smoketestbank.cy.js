describe("Test suite - conjunto de pruebas", () => {
    beforeEach(() => {
    // runs before each test in the block
        cy.visit('http://zero.webappsecurity.com')
    })

    it("Validar pagina inicio", () => {
        cy.get('.active > img').should('be.visible')
        cy.get('.active > .custom > h4').contains('Online Banking')
    })

    it("Validar E2E - transferesncia de fondos", () => {
        cy.get('#signin_button').click()
        cy.get('#user_login').type('username')
        cy.get('#user_password').type('password')
        cy.get('.btn').click()
        cy.get('#transfer_funds_tab > a').click()
        cy.get('#tf_fromAccountId').select('1')
        cy.get('#tf_toAccountId').select('5')
        cy.get('#tf_amount').type('500')
        cy.get('#tf_description').type('Transferencia de prueba 500')
        cy.get('#btn_submit').click()
        cy.get('#btn_submit').click()
        cy.get('.alert-success').contains('You successfully submitted your transaction')
    })
    it("Prueba de validacion de actualizacion del grafico", () => { //.only para ejecutar solo esta prueba
        cy.visit('http://zero.webappsecurity.com')
        cy.get('#signin_button').click()
        cy.get('#user_login').type('username')
        cy.get('#user_password').type('password')
        cy.get('.btn').click()
        cy.get('#money_map_tab > a').click()
        cy.get('#ext-sprite-1259').should('be.visible')
        cy.get('#ext-sprite-1167 > tspan').click()
        cy.get('#ext-sprite-1259').should('not.be.visible')
    })
    it("Validar pagina ", () => {
        
    })
})