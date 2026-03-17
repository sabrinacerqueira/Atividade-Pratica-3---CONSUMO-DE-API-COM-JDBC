
    SET statement_timeout = 0;
    SET lock_timeout = 0;
    SET idle_in_transaction_session_timeout = 0;
    SET transaction_timeout = 0;
    SET client_encoding = 'UTF8';
    SET standard_conforming_strings = on;
    SELECT pg_catalog.set_config('search_path', '', false);
    SET check_function_bodies = false;
    SET xmloption = content;
    SET client_min_messages = warning;
    SET row_security = off;

    SET default_tablespace = '';

    SET default_table_access_method = heap;

    --
    -- TOC entry 219 (class 1259 OID 16398)
    -- Name: empresa; Type: TABLE; Schema: public; Owner: postgres
    --
    -- Database: db_fornecedores


    CREATE TABLE public.empresa (
        razao_social character varying,
        nome_fantasia character varying,
        logradouro character varying,
        cnpj character varying NOT NULL
    );


    ALTER TABLE public.empresa OWNER TO postgres;

    --
    -- TOC entry 220 (class 1259 OID 16406)
    -- Name: socio; Type: TABLE; Schema: public; Owner: postgres
    --

    CREATE TABLE public.socio (
        nome_socio character varying,
        qualificacao_socio character varying,
        cnpj_cpf_do_socio character varying,
        cnpj_empresa character varying
    );


    ALTER TABLE public.socio OWNER TO postgres;

    --
    -- TOC entry 4860 (class 2606 OID 16426)
    -- Name: empresa empresa_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
    --

    ALTER TABLE ONLY public.empresa
        ADD CONSTRAINT empresa_pkey PRIMARY KEY (cnpj);


    --
    -- TOC entry 4861 (class 1259 OID 16432)
    -- Name: fki_cnpj; Type: INDEX; Schema: public; Owner: postgres
    --

    CREATE INDEX fki_cnpj ON public.socio USING btree (cnpj_empresa);


    --
    -- TOC entry 4862 (class 2606 OID 16427)
    -- Name: socio cnpj; Type: FK CONSTRAINT; Schema: public; Owner: postgres
    --

    ALTER TABLE ONLY public.socio
        ADD CONSTRAINT cnpj FOREIGN KEY (cnpj_empresa) REFERENCES public.empresa(cnpj);


    -- Completed on 2026-03-16 21:39:08

    --
    -- PostgreSQL database dump complete
    --


